<script setup lang="ts">
import { ref, onMounted, watch } from 'vue';
import { Search, Document, Folder,FolderOpened} from "@element-plus/icons-vue";
import { useContractStore } from "@/store/modules/contract";
import { getUserConTemplates } from "@/api/contract";

const store = useContractStore();
const activeTab = ref('personal');
const searchKeyword = ref('');
const loading = ref(false);
const treeData = ref<any[]>([]);
// 追踪当前选中的文件节点ID
const selectedNodeId=ref<number | string |null>(null);

// 映射 Tab 名字到后端需要的 scope 整数
const SCOPE_MAP: Record<string, number> = {
  personal: 1,
  department: 2,
  company: 3
};

/**
 * 获取模板列表
 * 后端返回的是 List<TemplateTreeVo>，即带有 children 的树形结构
 */
const fetchTemplates = async () => {
  loading.value = true;
  try {
    const res = await getUserConTemplates(
        SCOPE_MAP[activeTab.value],
        searchKeyword.value
    );
    // 使用后端返回的树形数据
    treeData.value = res.data || [];
  } catch (error) {
    console.error("加载模板失败:", error);
  } finally {
    loading.value = false;
  }
};

// 监听刷新信号
watch(() => store.refreshTrigger, fetchTemplates);
// 监听tab变化
watch(activeTab, fetchTemplates);

const handleNodeClick = (data: any) => {
  if (data.isFolder) {
    return; // 点击文件夹不执行加载逻辑
  }
  // 如果点击的是文件，记录当前选中的节点ID
  selectedNodeId.value=data.id;
  // 如果是模板文件，调用 store 加载
  store.loadTemplate(data);
};

onMounted(fetchTemplates);
</script>

<template>
  <div class="template-sidebar" v-loading="loading">
    <!-- 分类栏 -->
    <el-tabs v-model="activeTab" stretch>
      <el-tab-pane label="个人" name="personal" />
      <el-tab-pane label="部门" name="department" />
      <el-tab-pane label="全司" name="company" />
    </el-tabs>
    <!--  搜索框  -->
    <div class="search-box">
      <el-input v-model="searchKeyword" placeholder="搜索模板..." :prefix-icon="Search" clearable @input="fetchTemplates" />
    </div>

    <!-- 节点树 -->
    <el-scrollbar>
      <el-tree :data="treeData"
               node-key="id"
               :default-expand-all="true"
               :hightlight-current="true"
               :expand-on-click-node="true"
               :indent="22"
               @node-click="handleNodeClick">
        <template #default="{ node, data }">
          <div class="tree-menu-tree" style="width:100%; cursor:pointer;user-select:none;">
            <span v-if="data.isFolder" style="display:flex; align-items:center;">
              <el-icon v-if="node.expanded" style="margin:0 6px 0 0;" size="16" class="icon"><FolderOpened/></el-icon>
              <el-icon v-else style="margin:0 6px 0 0;" size="16" class="icon"><Folder/></el-icon>
              <small style="font-size:14px;"><span>{{node.label}}</span></small>
            </span>

            <span v-else style="display:flex;align-items: center;">
              <el-icon style="margin:0 6px 0 0;" size="16" class="icon"><Document/></el-icon>
              <samll style="font-size:14px"
                      :class="{'node-selected':selectedNodeId===data.id}">
                <span>{{node.label}}</span>
              </samll>
            </span>
          </div>
        </template>
      </el-tree>
    </el-scrollbar>
  </div>
</template>

<style scoped lang="scss">
.template-sidebar {
  height: 100%;
  display: flex;
  flex-direction: column;
  padding: 15px;

  .search-box {
    margin: 15px 0;
  }

  :deep(.el-tree) {
    background-color: transparent;

    /* 隐藏所有默认的展开/折叠三角箭头图标 */
    .el-tree-node__expand-icon {
      display: none;
    }

    /* 给文件图标加点蓝色 */
    .icon {
      color: #409eff;
      transition: color 0.2s;
    }


    /* ---- 辅助线核心逻辑 ---- */
    .el-tree-node {
      position: relative;
      width: auto;
      padding-left: 13px;

      /* 竖线 */
      &::before {
        width: 1px;
        height: 100%;
        content: '';
        position: absolute;
        top: -38px;
        bottom: 0;
        left: 0;
        right: auto;
        border-width: 1px;
        border-left: 1px solid #b8b9bb;
      }

      /* 横线 */
      &::after {
        width: 13px;
        height: 13px;
        content: '';
        position: absolute;
        z-index: 0;
        left: 0;
        right: auto;
        top: 12px;
        bottom: auto;
        border-width: 1px;
        border-top: 1px solid #b8b9bb;
      }

      .el-tree-node__content {
        position: relative;
        z-index: 1;
        color: inherit;
        padding-left: 0 !important;
        cursor: pointer;
        background-color: transparent;

        .tree-menu-tree {
          background-color: transparent;
          transition: background-color 0.2s ease, color 0.2s ease;
          color: inherit;
        }

        .node-selected {
          color: #ffffff;
          font-weight: bold;
        }
      }

      /* 悬停变色效果 */
      .el-tree-node__content:hover {
        background-color: #5183B4 !important;

        .tree-menu-tree {
          color: #ffffff !important;
        }
        .icon {
          color: #ffffff !important;
        }
      }

      /* 选中变色效果 */
      &:has(.node-selected) {
        > .el-tree-node__content {
          background-color: #5183B4 !important;

          .tree-menu-tree {
            color: #ffffff !important;
          }
          .icon {
            color: #ffffff !important;
          }
        }
      }

      .el-tree-node__children {
        padding-left: 12px;
      }

      /* 最后一个节点截断竖线 */
      &:last-child::before {
        height: 50px;
      }
    }

    /* 第一层节点不要画线 */
    > .el-tree-node {
      padding-left: 0;

      &::before {
        border-left: none;
      }

      &::after {
        border-top: none;
      }
    }
  }
}
</style>
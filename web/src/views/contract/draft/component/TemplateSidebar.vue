<script setup lang="ts">
import { ref, onMounted, watch } from 'vue';
import { Search, Document, Folder } from "@element-plus/icons-vue";
import { useContractStore } from "@/store/modules/contract";
import { getUserConTemplates } from "@/api/contract";

const store = useContractStore();
const activeTab = ref('personal');
const searchKeyword = ref('');
const loading = ref(false);
const treeData = ref<any[]>([]);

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
               @node-click="handleNodeClick">
        <template #default="{ node, data }">
          <span class="custom-node">
            <el-icon v-if="data.isFolder"><Folder /></el-icon>
            <el-icon v-else color="#409eff"><Document /></el-icon>
            <span>{{ node.label }}</span>
          </span>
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

  .custom-node {
    display: flex;
    align-items: center;
    gap: 8px;
    font-size: 14px;
  }
}
</style>
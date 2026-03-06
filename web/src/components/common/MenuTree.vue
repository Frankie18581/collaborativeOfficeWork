<script setup lang="ts">
import { ref,watch, nextTick } from 'vue'
import {Document, Folder, FolderOpened} from "@element-plus/icons-vue";
import {type MenuItem } from '@/api/menu';
import type { PropType } from 'vue';
import {TreeNodeData, TreeNode, ElTree} from 'element-plus';
import { useRouter,useRoute } from 'vue-router';
// 树节点属性映射关系
// const props = defineProps({
//   props: {
//     type: Object,
//     required: true
//   },
//   data: {
//     type: Array as PropType<MenuItem[]>,
//     default: () => []
//   },
//   color: {
//     type: String,
//     default: '#FFFFFF'
//   },
//   size: {
//     type: String,
//     default: '18px'
//   }
// })
const props=defineProps({
  props:{
    type:Object,
    required:true
  },
  menuData:{
    type:Array as PropType<MenuItem[]>,
    default:()=>[]
  },
  color: {
    type: String,
    default: '#FFFFFF'
  },
  size: {
    type: String,
    default: '18px'
  }
})

// 定义事件
const emit = defineEmits(['node-click', 'node-select'])
// 实例化路由器
const router=useRouter();
const route=useRoute();
// 树组件引用
const treeRef = ref<InstanceType<typeof ElTree>| null>(null);

// 跟踪选中的节点
const selectedNode = ref<TreeNode | null>(null)
const selectedData = ref<MenuItem | null>(null)

// ===================== 递归查找节点 =====================
function findNodeByRoutePath(nodes: MenuItem[], path: string): MenuItem | null {
  for (const node of nodes) {
    if (node.routePath === path) {
      return node;
    }
    if (node.children?.length) {
      const found = findNodeByRoutePath(node.children, path);
      if (found) return found;
    }
  }
  return null;
}

// ===================== 监听路由变化 =====================
watch(
    () => route.path,
    (newPath) => {
      // 在菜单数据中查找与当前路由匹配的节点
      const matchedNode = findNodeByRoutePath(props.menuData, newPath);
      if (matchedNode) {
        selectedData.value = matchedNode;
        // 使用 el-tree 的 API 设置高亮
        nextTick(() => {
          treeRef.value?.setCurrentKey(matchedNode.id);
        });
      }
    },
    { immediate: true }  // 页面刷新时也生效
)

// ===================== 监听菜单数据变化 =====================
// （切换系统时 menuData 会变，需要重新匹配）
watch(
    () => props.menuData,
    (newData) => {
      if (newData?.length) {
        const matchedNode = findNodeByRoutePath(newData, route.path);
        if (matchedNode) {
          selectedData.value = matchedNode;
          nextTick(() => {
            treeRef.value?.setCurrentKey(matchedNode.id);
          });
        } else {
          // 当前路由不在新菜单中，清除选中
          selectedData.value = null;
          selectedNode.value = null;
          nextTick(() => {
            treeRef.value?.setCurrentKey(undefined);
          });
        }
      }
    },
    { deep: true }
)

/**
 * 树组件点击事件句柄方法
 * type为1的是页面（可点击），type为0的是菜单（只能展开/收缩）
 */
// data node self
const handleNodeClick = (data:MenuItem, node:TreeNode) => {
  // 检查节点的type是否为1（页面）
  const isPageType = data.type === 1
  if (isPageType) {
    // type为1的页面节点：设置选中节点和触发事件
    selectedNode.value = node
    selectedData.value = data
    // 路由跳转
    if(data.routePath){
      console.log("触发路由逻辑");
      // 检查是否是外链
      if(data.routePath.startsWith('http')){
        window.open(data.routePath,'_blank');
      }else{
      // 路由跳转
        router.push(data.routePath).catch(err=>{
          console.warn('路由跳转错误：',err);
        });
      }
    }

    // 触发事件
    emit('node-click', data ,node)
    emit('node-select', node, data)
  }
};
</script>

<template>
  <div class="element-plus-tree">
    <el-tree
        ref="treeRef"
        :data="props.menuData"
        :props="props.props"
        :show-checkbox="false"
        :default-expand-all="true"
        :highlight-current="true"
        :expand-on-click-node="true"
        :indent="22"
        node-key="id"
        :current-node-key="selectedData?.id"
        @node-click="handleNodeClick"
    >
      <template #default="{ node, data }">
        <div class="tree-menu-tree" style="width: 100%; cursor: pointer; user-select: none;">
          <span v-if="!node.isLeaf" style="display: flex; align-items: center;"
                :style="{'color': props.color, 'font-size': props.size}">
            <el-icon v-if="node.expanded" style="margin: 0 6px 0 0;" size="16"><FolderOpened/></el-icon>
            <el-icon v-else style="margin: 0 6px 0 0;" size="16"><Folder/></el-icon>
            <small :style="{'font-size': props.size}" :class="{ 'node-selected': selectedData?.id===data.id }">
              <span>{{ node.label }}</span>
            </small>
          </span>

          <span v-else style="display: flex; align-items: center;"
                :style="{'color': props.color, 'font-size': props.size}">
            <el-icon style="margin: 0 6px 0 0;" size="16">
              <Document/>
            </el-icon>
            <small :style="{'font-size': props.size}"
                   :class="{ 'node-selected': selectedData?.id===data.id }">
             <span>{{ node.label }}</span>
            </small>
          </span>
        </div>
      </template>
    </el-tree>
  </div>
</template>

<style lang="less" scoped>
.element-plus-tree {
  background-color: transparent; /* 取消白色背景 */

  :deep(.el-tree) {
    background-color: transparent; /* 取消白色背景 */
    /* ---- ---- ---- ---- ^（节点对齐）---- ---- ---- ---- */

    .el-tree-node {
      /* ^ 展开/折叠图标 */

      i.el-tree-node__expand-icon {
        display: none; // 隐藏所有展开/折叠图标
      }

      /* / 展开/折叠图标 */

      .el-tree-node__content {
        small {
          //font-size: 13px;
        }
      }
    }

    /* ---- ---- ---- ---- /（节点对齐）---- ---- ---- ---- */

    /* ---- ---- ---- ---- ^（文字高亮）---- ---- ---- ---- */

    .el-tree-node.is-current {
      .el-tree-node__content {
        //background-color: transparent !important; /* 移除默认的白色背景 */
        small {
          color: white;
        }
      }
      .el-tree-node__children {
        small {
          color: unset;
        }
      }
    }

    /* ---- ---- ---- ---- /（文字高亮）---- ---- ---- ---- */

    /* ---- ---- ---- ---- ^（新增辅助线）---- ---- ---- ---- */
    /* ^ 树节点 */

    .el-tree-node {
      position: relative;
      width: auto;
      // width: max-content; // 显示文字宽度
      padding-left: 13px;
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
        cursor: pointer; /* 显示指针光标 */
        background-color: transparent; /* 确保整行背景透明 */
        
        .tree-menu-tree {
          background-color: transparent; /* 默认透明背景 */
          transition: background-color 0.2s ease; /* 添加过渡效果 */
          color: inherit; /* 继承父级颜色 */
        }
        .node-selected {
          color: #ffffff; /* 白色文字确保可读性 */
          font-weight: bold; /* 选中状态的文字加粗 */
        }

        /* ^ 复选框 */
        /* 复选框相关样式已移除 */
        /* / 复选框 */
      }
      
      /* 悬停时的样式 */
      .el-tree-node__content:hover {
        background-color: #5183B4 !important;
        
        .tree-menu-tree {
          color: #ffffff !important;
        }
      }
      
      /* 选中节点的背景颜色 */
      .el-tree-node:has(.node-selected) {
        .el-tree-node__content {
          background-color: #5183B4 !important;
          
          .tree-menu-tree {
            color: #ffffff !important;
          }
        }
        
        /* 确保子菜单不继承父菜单背景色，但允许子菜单自己选中 */
        .el-tree-node__children .el-tree-node__content:not(:has(.node-selected)) {
          background-color: transparent !important;
          
          .tree-menu-tree {
            color: inherit !important;
          }
        }
      }

      .el-tree-node__children {
        padding-left: 12px;
      }

      &:last-child::before {
        height: 50px;
      }
    }

    /* / 树节点 */

    /* ^ 第一层节点 */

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
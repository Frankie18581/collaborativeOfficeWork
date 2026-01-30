<template>
  <div class="nav-bar admin-menu"> <!--左侧导航栏-->
    <button class="nav-bar-header menu-header"><span>功能菜单</span></button>
    
    <div class="menu-scroll-container">
      <ul class="menu-list">
        <li v-for="(item,index) in menuData":key="index" class="menu-item-wrapper">
          <!--一级菜单-->
          <div class="menu-item-title":class="{'is-active':item.isOpen}" @dblclick="toggleMenu(index)">
            <span class="item-icon"> <!--图标-->
              <svg v-if="item.icon === 'home'" viewBox="0 0 24 24" width="16" height="16" stroke="currentColor" stroke-width="2" fill="none"><path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"></path></svg>
              <svg v-else-if="item.icon === 'folder'" viewBox="0 0 24 24" width="16" height="16" stroke="currentColor" stroke-width="2" fill="none"><path d="M22 19a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h5l2 3h9a2 2 0 0 1 2 2z"></path></svg>
            </span>
            <!--文字-->
            <span class="item-text">{{item.title}}</span>
            <span v-if="item.children && item.children.length > 0" class="arrow-icon">
              <svg viewBox="0 0 24 24" width="14" height="14" stroke="currentColor" stroke-width="2" fill="none" stroke-linecap="round" stroke-linejoin="round"><polyline points="6 9 12 15 18 9"></polyline></svg>
            </span>
          </div><!--end of menu-item-title-->

          <!--二级菜单-->
          <ul v-show="item.isOpen" class="sub-menu-list">
            <li v-for="(subItem, subIndex) in item.children" 
              :key="subIndex" class="sub-menu-item">
              {{ subItem }}
            </li>
          </ul>

        </li>
      </ul>
    </div> <!--end of menu-scroll-container-->

  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';

// 定义菜单数据
const menuData = ref([
  {
    title: '合同管理系统',
    icon: 'home',
    isOpen: true,
    children: ['测试']
  },
  {
    title: '日常业务',
    icon: 'folder',
    isOpen: false,
    children: ['合同列表', '模板维护', '合同列表2', '合同列表3']
  },
  {
    title: '查询统计',
    icon: 'folder',
    isOpen: false,
    children: ['实收日报', '汇总日报', '月度报表']
  },
  {
    title: '字典维护',
    icon: 'folder',
    isOpen: false,
    children: ['合同类型', '客户信息', '部门设置']
  },
  { title: '其他功能1', icon: 'folder', isOpen: false, children: ['测试A', '测试B'] },
  { title: '其他功能2', icon: 'folder', isOpen: false, children: ['测试D', '测试C'] },
  { title: '其他功能3', icon: 'folder', isOpen: false, children: ['测试E', '测试F'] },
]);

//菜单展开/收起状态
const toggleMenu = (index) => {
  menuData.value[index].isOpen = !menuData.value[index].isOpen;
};
</script>

<style scoped lang="scss">
.nav-bar {
  background: linear-gradient(to bottom, #8dacd0, #2a587c);    
  color: #fff;
  display: flex;
  flex-direction: column;
}

.nav-bar-header {
    width:160px;
    margin-top:7px;
    margin-left:23px;

    justify-content: center;
    background-color: #5c90b6;
    border:none;
    border-radius:20px;

    color:white;
    font-size:16px;
    font-weight: 600;
    white-space:nowrap;

    cursor:pointer;
    transition:background-color 0.2s ease-in-out;

    &:hover {
      background-color: #5c98c3; 
      span{
          transform: translateY(1px); 
      }
    }
}

.nav-bar-header span
{
  transition:transform 0.2s ease-in-out;
}

.menu-scroll-container
{
  //flex:1;
  height: 450px;
  overflow-y:auto;
  margin-top:15px;
  width:100%;
}

.menu-list
{
  list-style: none;
  padding:0;
  margin:0;
}

.menu-item-wrapper
{
  margin-bottom: 5px;
}

.menu-item-title
{
  display:flex;
  align-items: center;
  padding:12px 20px;
  cursor:pointer;
  transition:background-color 0.2s;
  user-select:none;

  &:hover{background-color: rgba(255,255,255,0.1);}
}

/* 图标样式 */
.item-icon {
  margin-right: 10px;
  display: flex;
  align-items: center;
  width:16px;
  opacity: 0.9;
}

/* 文字样式 */
.item-text {
  flex: 1;
  font-size: 15px;
  font-weight: 500;
}

/* 箭头样式 */
.arrow-icon {
  display: flex;
  align-items: center;
  transition: transform 0.3s ease; 
}

/* 菜单展开时，箭头旋转 */
.is-active .arrow-icon {
  transform: rotate(180deg);
}

/* --- 子菜单样式 --- */
.sub-menu-list {
  list-style: none;
  padding: 0;
  margin: 0;
  background-color: transparent;
  position: relative;
}

.sub-menu-item {
  position: relative;
  padding: 8px 0 8px 50px;
  font-size: 14px;
  color: rgba(235, 232, 232, 0.9);
  cursor: pointer;
  transition: color 0.2s;

  &:hover {
    color: #ffffff;
  }

  /* --- 绘制线条 --- */
  $line-color: rgba(255, 255, 255, 0.4); 

  /* 竖线 */
  &::before {
    content: '';
    position: absolute;

    left: 28px; 
    top: 0;
    bottom: 0;
    width: 1px;
    background-color: $line-color;
  }

  /* 横线 */
  &::after {
    content: '';
    position: absolute;
    left: 28px;
    top: 50%;
    width: 15px;
    height: 1px;
    background-color: $line-color;
  }

  &:last-child::before {
    height: 50%;
  }
}

</style>
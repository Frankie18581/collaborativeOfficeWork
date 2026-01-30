<template>
  <div class="admin-header"> <!--顶部-->
    <div class="header-left">
        <div class="logo">
            <div class="logo-text">协同化办公系统</div>
        </div>
    </div> <!--end of header-left-->
    
    <div class="header-center">
            <span>当前部门：</span>
            <select class="dept-select">
                <option>部门选择</option>
                <option>部门1</option>
                <option>部门2</option>
            </select>
    </div><!--end of header-center-->

    <div class="header-right">
        <div class="info-item"><span>时间：{{currentTime}}</span></div>
        
        <!-- 用户信息 + 下拉菜单 -->
        <div class="user-info-container">
            <div class="user-trigger">
                 <span>姓名：张小丽</span>
            </div>
            
            <!-- 下拉框本体 -->
            <div class="user-dropdown">
                <div class="dropdown-item">个人中心</div>
                <div class="dropdown-divider"></div>
                <div class="dropdown-item">锁定屏幕</div>
                <div class="dropdown-divider"></div>
                <div class="dropdown-item logout">退出登录</div>
            </div>
        </div>

        <button class="action-item btn-logout">注销</button>
    </div> <!--end of header-right-->
  </div> <!--end of admin-header-->
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue';

const currentTime = ref('');
let timer: any = null;

const updateTime = () => {
  const date = new Date();
  
  // 1. 单独格式化日期
  const dateStr = new Intl.DateTimeFormat('zh-CN', {
    timeZone: 'Asia/Shanghai',
    year: 'numeric',
    month: 'long',
    day: 'numeric',
  }).format(date);

  // 2. 单独格式化星期
  const weekStr = new Intl.DateTimeFormat('zh-CN', {
    timeZone: 'Asia/Shanghai',
    weekday: 'long', 
  }).format(date);

  currentTime.value = `${dateStr} ${weekStr}`;
};

onMounted(() => {
  updateTime();
  timer = setInterval(updateTime, 60000); 
});

onUnmounted(() => {
  if (timer) clearInterval(timer);
});
</script>

<style scoped lang="scss">
.system-title
{
    font-family: "SF UI Text",system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
    font-weight: bold;
    font-size:20px;
    color: #101010;
    line-height: 30px;
}

.header-right
{
    display:flex;
    align-items: center;
    gap:25px;
}

.info-item
{
    display:flex;
    align-items: center;
    font-size:16px;
    //SF Pro Text-regular
    font-family: "SF Pro Text", -apple-system, BlinkMacSystemFont, sans-serif;
    color:#000000;
}

.header-center
{
    justify-content: center;
}

.dept-select
{
    font-size:16px;
    border-radius:6px;
    width:160px;
    height: 33px;
    font-family: "PingFang SC", -apple-system, BlinkMacSystemFont, sans-serif;

    appearance: none; /*去除原生样式*/
    -webkit-appearance: none;
    -moz-appearance: none;
    
    border-radius: 4px;
    //background-color: #fff;
    background-color:var(--surface);
    padding: 5px 15px;      /* 上下5px，左右15px */
    padding-right: 30px; 
    background-image: url("data:image/svg+xml;charset=utf-8,%3Csvg width='10' height='6' viewBox='0 0 10 6' xmlns='http://www.w3.org/2000/svg'%3E%3Cpath d='M1 1l4 4 4-4' stroke='%23666' stroke-width='1.5' fill='none' fill-rule='evenodd' stroke-linecap='round' stroke-linejoin='round'/%3E%3C/svg%3E");
    background-repeat: no-repeat;
    background-position: right 10px center; 
    
    cursor: pointer;
    outline: none;
    transition: border-color 0.2s;

    &:hover
    {
        border-color: #8dacd0;
    }

}

.user-info-container {
    position: relative; // 作为定位基准
    cursor: pointer;
    height: 100%;
    display: flex;
    align-items: center;

    &:hover {
        .user-trigger {
            color: $primary;
        }
        .user-dropdown {
            opacity: 1;
            visibility: visible;
            transform: translateY(0);
        }
    }
}

.user-trigger {
    padding: 4px 8px;
    transition: color 0.3s ease;
    // 保持原来的字体设置
    font-size: 16px; 
    font-family: "SF Pro Text", -apple-system, sans-serif;
}

// 下拉菜单核心样式
.user-dropdown {
    position: absolute;
    top: 40px;
   //left: 50%;
    transform: translateX(-50%) translateY(-10px);
    
    width: 140px;
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
    padding: 10px 0;
    z-index: 2000;
    
    //动画状态
    opacity: 0;
    visibility: hidden;
    transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.dropdown-item {
    padding: 10px 0;
    text-align: center;
    color: $primary;
    font-size: 16px;
    cursor: pointer;
    transition: background-color 0.2s;

    &:hover {
        background-color: #f5f7fa;
    }
}

.dropdown-divider {
    height: 1px;
    background-color: #ebeef5;
    margin: 2px 15px;
}

.btn-logout
{
    height:30px;
    width: 60px;
    background-color:#E54F5C;
    border:none;
    border-radius:4px;
    cursor:pointer;
    //PingFangSC-regular
    font-family: "PingFang SC", -apple-system, BlinkMacSystemFont, sans-serif;
    font-size:14px;
    color:#ffffff;

    &:hover
    {
        background-color:#d64b53
    }
}

</style>
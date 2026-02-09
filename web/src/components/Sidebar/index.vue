<script setup lang="ts">
import MenuContent from './MenuContent.vue';
import SystemFooter from './SystemFooter.vue';
</script>

<template>
    <div class="nav-bar admin-menu">
        <button class="nav-bar-header menu-header"><span>功能菜单</span></button>
        <main class="menu-scroll menu-content">
            <menu-content/>
        </main>
        <footer class="menu-footer">
            <system-footer/>
        </footer>
    </div>
</template>

<style scoped lang="scss">
.nav-bar{
    height: 100vh;
    background: linear-gradient(to bottom, #8dacd0, #2a587c);    
    color: #fff;
    display: flex;
    flex-direction: column;
    align-items: center;
}

.nav-bar-header{
    
    width: 160px;
    margin-top:6px;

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

.nav-bar-header span{
    transition: transform 0.2s ease-in-out;
}

.menu-content{
    margin-top: 3px;
    width: 100%;
}
.menu-footer{
    width: 100%;
}
</style>
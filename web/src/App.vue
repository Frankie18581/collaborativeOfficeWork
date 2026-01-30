<template>
  <div id="app">
    <router-view/>
  </div>
</template>

<script lang="ts" setup>

</script>

<style lang="scss">
.el-message {
  z-index: 10000 !important;
}

* {
  margin: 0;
  padding: 0;
  font-family: "font";
  box-sizing: border-box;
}

/* 应用主容器 */
#app {
  height: 100vh;
  // width:100vw;
  /* overflow: hidden; 允许页面内容滚动 */
  display: flex;
  flex-direction: column;
}

html, body {
  height: 100%;
  overflow: auto;
}
</style>
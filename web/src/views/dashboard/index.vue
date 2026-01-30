<template>
  <div class="dashboard-page">
    <div class="main-layout">
      <div class="header-section">
        <!-- <WelcomeCard/>
        <QuickActions/>
        <ContactSearch/> -->
        <el-card>Welcome card</el-card>
        <el-card>Quick actions</el-card>
        <el-card>Contact search</el-card>
      </div>

      <div class="left-content">
        <el-card>公告区域</el-card>
        <el-card style="margin-top: 20px;">日程安排</el-card>
      </div>

      <div class="right-content">
        <TodoCard />
      </div>
    </div>
  </div>
</template>

<script setup>
import TodoCard from './TodoCard.vue'
</script>

<style scoped lang="scss">
.dashboard-page {
  padding: 20px;
  background-color: #eeee;
  //min-height: 100vh;
  .main-layout {
    display: grid;
    grid-template-columns: 2fr 1fr; // 左侧占2份，右侧占1份
    gap: 20px;
  }
}
</style>
<script setup lang="ts">
import { ref, reactive,onMounted,watch} from 'vue';
import { Filter,Refresh } from "@element-plus/icons-vue";
import { getProjectManageTaskBySearch,getMyActivities,getUserTaskFollow,getUserWorkSpace } from "@/api/projectManage"

const BUSINESS_TYPE_MAP: Record<string, number>={
  '需求':0,
  '缺陷':1,
  '任务':2,
  '看板卡片':3
};

const DUE_TIME_TYPE_MAP:Record<string, number>={
  '今天到期':0,
  '本周到期':1,
  '已过期':2,
  '其他':3
};

// 完成状态：0规划中，1实现中，2已实现
const TASK_STATUS_MAP:Record<number, string>={
  0:'规划中',
  1:'实现中',
  2:'已实现'
};

const TASK_PRIORITY_MAP:Record<number, string>={
  0:'High',
  1:'Middle',
  2:'Low',
  3:'Nice To Have'
};

// --- 常量定义 ---
const RECENT_WORKSPACE_CACHE_KEY='recent_visited_workspaces';
// --- 状态定义 ---
// 最近访问的工作空间列表，从缓存加载
const workSpaceList = ref<any[]>([]);

const todoHasData = ref(true); // 控制“我的待办”是否有数据
const showFilterPanel = ref(false);  // 控制筛选面板
const todoTask = ref<any[]>([]); // 我的代办列表

const activitiesHasData = ref(true); // 控制“我的动态”是否有数据

const allWorkspaces = ref<any[]>([]); // 所有工作空间列表

// 筛选条件
const filters = reactive({
  spaceId:null as number | null,
  businessName: [] as string[],
  dueTimeType:[] as string[],
});

// 关注的任务列表
const taskFollow = ref<any[]>([]);

// 我的动态
const myActivities = ref<any[]>([]);

// 加载状态
const loading = reactive({
  todo:false,
  follow:false,
  activities:false
});

// --- 方法 ---
const fetchWorkSpaceFromCache = () =>{
  try {
    const cachedData = localStorage.getItem(RECENT_WORKSPACE_CACHE_KEY);
    if(cachedData){
      const parsedList = JSON.parse(cachedData);
      workSpaceList.value = Array.isArray(parsedList) ? parsedList : [];
    }else {
      workSpaceList.value = [];
    }
  }catch (error){
    console.error('读取工作空间缓存失败',error);
    workSpaceList.value=[];
    localStorage.removeItem(RECENT_WORKSPACE_CACHE_KEY);
  }
};

// 获取所有工作空间
const fetchAllWorkspaces = async () =>{
  try {
    const res = await getUserWorkSpace();
    if(res && res.data){
      allWorkspaces.value = res.data;
    }
  }catch (error){
    console.error('获取所有工作空间列表失败',error);
    allWorkspaces.value = [];
  }
}

// 获取代办任务
const fetchTodoTasks = async ()=>{
  loading.todo=true;
  try {
    const transformedBusinessTypes = filters.businessName.length ? filters.businessName.map(typeStr => BUSINESS_TYPE_MAP[typeStr]) : undefined;
    const transformedTimeType = filters.dueTimeType && filters.dueTimeType.length ? filters.dueTimeType.map(typeStr => DUE_TIME_TYPE_MAP[typeStr]) : undefined;

    //const spaceNameParam = (filters.spaceName && filters.spaceName !== '所有项目' && filters.spaceName !== '') ? filters.spaceName : undefined;
    const spaceIdParam = filters.spaceId != null && filters.spaceId !== undefined ? filters.spaceId : undefined;
    const params = {
      //spaceName:spaceNameParam,
      spaceId:spaceIdParam,
      businessType:transformedBusinessTypes,
      dueTimeType: transformedTimeType
    };
    const res = await getProjectManageTaskBySearch(params);
    if(res && res.data && res.data.length > 0){
      todoTask.value = res.data;
      todoHasData.value = true;
    }else {
      todoTask.value = [];
      todoHasData.value = false;
    }
  }catch (error){
    console.error('获取代办任务失败，',error);
    todoTask.value = [];
    todoHasData.value = false;
  }finally {
    loading.todo = false;
  }
};

// 获取关注的任务
const fetchFollowTasks = async () =>{
  loading.follow = true;
  try {
    const res = await getUserTaskFollow();
    if(res && res.data && res.data.length > 0){
      taskFollow.value = res.data;
    }else {
      taskFollow.value = [];
    }
  }catch (error){
    console.error('获取关注任务列表失败，',error);
    taskFollow.value = [];
  }finally {
    loading.follow = false;
  }
};

// 获取我的动态
const fetchActivities = async () => {
  loading.activities = true;
  try {
    const res = await getMyActivities();
    if(res && res.data && res.data.length > 0){
      myActivities.value = res.data;
      activitiesHasData.value = true;
    }else {
      myActivities.value = [];
      activitiesHasData.value = false;
    }
  }catch (error){
    console.error('获取我的动态失败，',error);
    myActivities.value = [];
    activitiesHasData.value = false;
  }finally {
    loading.activities = false;
  }
};

watch(filters, ()=>{
  fetchTodoTasks();
},{deep:true});

onMounted(()=>{
  fetchWorkSpaceFromCache();
  fetchAllWorkspaces();
  fetchTodoTasks();
  fetchFollowTasks();
  fetchActivities();
});

</script>

<template lang="html">
  <div class="page-container">
    <!--  最近访问的工作空间  -->
    <div class="card recent-workSpace-card">
      <div class="recent-workSpace-title">最近访问空间</div>
      <div class="space-list">
        <template v-if="workSpaceList.length > 0">
          <div v-for="space in workSpaceList" :key="space.id" class="space-item">
            <div class="icon">{{ space.name ? space.name.charAt(0) : ' ' }}</div>
            <div class="info">
              <div class="name">{{ space.name }}</div>
              <div class="members">成员数 {{ space.memberCount }}</div>
            </div>
          </div>
        </template>
        <div v-else class="empty-text">暂无最近访问记录</div>
      </div>
    </div>

    <div class="cards-grid">
      <!-- 我的待办 -->
      <div class="card function-card">
        <div class="card-header">
          <div class="card-title-with-icon">
            <div class="title-icon-wrapper">
              <img src="@/assets/image/projectManage/riFill-time-fill 1@1x.png" alt="icon">
            </div>
            <span class="card-title">我的代办</span>
          </div>
          <div class="actions">
            <el-icon class="icon" @click="fetchTodoTasks"><Refresh/></el-icon>
            <el-icon class="icon filter-icon" @click="showFilterPanel=!showFilterPanel"><Filter/></el-icon>
          </div>
        </div>

        <div class="card-content todo-card-content" v-loading="loading.todo">
          <div class="todo-list-wrapper">
            <!-- 表头 -->
            <div class="table-header todo-grid" v-if="todoHasData">
              <div>标题</div>
              <div>状态</div>
              <div>所属项目</div>
              <div>截止时间</div>
              <div>优先级</div>
            </div>
            <!-- 数据行或空状态 -->
            <template v-if="todoHasData">
              <div v-for="task in todoTask" :key="task.id" class="table-row todo-grid">
                <div>{{ task.title }}</div>
                <div>{{ TASK_STATUS_MAP[task.completeStatus] }}</div>
                <div>{{ task.parentProject }}</div>
                <div>{{ task.dueTime.split('T')[0] }}</div>
                <div>{{ TASK_PRIORITY_MAP[task.priority] }}</div>
              </div>
            </template>
            <div class="empty-state" v-else>
              <div class="empty-icon-wrapper">
                <div class="empty-icon">✓</div>
              </div>
              <div class="empty-text">你完成了所有的待办项，太有效率了</div>
            </div>
          </div>

          <!-- 筛选面板 -->
          <div v-if="showFilterPanel" class="filter-panel">
            <h4 class="filter-title">筛选</h4>
            <div class="filter-group">
              <label class="filter-label">项目</label>
              <select v-model="filters.spaceId" class="filter-select" @change="fetchTodoTasks">
                <option :value="null">所有项目</option>
                <option v-for="ws in allWorkspaces" :key="ws.id" :value="ws.id">{{ws.spaceName}}</option>
              </select>
            </div>
            <div class="filter-group">
              <label class="filter-label">业务类型</label>
              <div class="filter-options">
                <label><input type="checkbox" value="需求" v-model="filters.businessName">需求</label>
                <label><input type="checkbox" value="缺陷" v-model="filters.businessName">缺陷</label>
                <label><input type="checkbox" value="任务" v-model="filters.businessName">任务</label>
                <label><input type="checkbox" value="看板卡片" v-model="filters.businessName">看板卡片</label>
              </div>
            </div>
            <div class="filter-group">
              <label class="filter-label">截止时间</label>
              <div class="filter-options">
                <label><input type="checkbox" value="今天到期" v-model="filters.dueTimeType">今天到期</label>
                <label><input type="checkbox" value="本周到期" v-model="filters.dueTimeType">本周到期</label>
              </div>
              <div class="filter-options">
                <label><input type="checkbox" value="已过期" v-model="filters.dueTimeType">已过期</label>
                <label><input type="checkbox" value="其他" v-model="filters.dueTimeType">其他</label>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 我关注的 -->
      <div class="card function-card">
        <div class="card-header">
          <div class="card-title-with-icon">
            <div class="title-icon-wrapper">
              <img src="@/assets/image/projectManage/riFill-time-fill 1@1x.png" alt="icon">
            </div>
            <span class="card-title">我关注的</span>
          </div>
          <div class="actions">
            <el-icon class="icon" @click="fetchFollowTasks"><Refresh/></el-icon>
          </div>
        </div>
        <div class="card-content" v-loading="loading.follow">
          <div class="table-header follow-grid">
            <div>ID</div>
            <div>标题</div>
            <div>所属项目</div>
            <div>操作</div>
          </div>
          <div v-for="follow in taskFollow" :key="follow.id" class="table-row follow-grid">
            <div>{{ follow.targetId }}</div>
            <div>{{ follow.title }}</div>
            <div>{{ follow.belowProject }}</div>
            <div><button class="btn-sm">操作</button></div>
          </div>
        </div>
      </div>

      <!-- 我的动态 -->
      <div class="card function-card full-width">
        <div class="card-header">
          <div class="card-title-with-icon">
            <div class="title-icon-wrapper">
              <img src="@/assets/image/projectManage/riFill-time-fill 1@1x.png" alt="icon">
            </div>
            <span class="card-title">我的动态</span>
          </div>
          <div class="actions">
            <el-icon class="icon" @click="fetchActivities"><Refresh/></el-icon>
          </div>
        </div>
        <div class="card-content" v-loading="loading.activities">
          <template v-if="activitiesHasData">
            <div v-for="activity in myActivities" :key="activity.id" class="activity-item">
              <div class="activity-header">
                <span class="activity-action-desc">{{ activity.businessAction }}{{activity.timeAgo}}</span>
                <div class="activity-workspace-name">{{ activity.workSpaceName }}</div>
              </div>
              <div class="activity-content-detail">
                <strong>内容：</strong>{{ activity.contentDetail }}
              </div>
            </div>
          </template>
          <div class="empty-state" v-else>
            <div class="empty-icon-wrapper-round">
              <div class="empty-icon-small">✕</div>
            </div>
            <div class="empty-text">近期无项目管理系统操作</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
/* 基本布局和变量 */
.page-container {
  width: 100%;
  display: flex;
  flex-direction: column;
  background-color: #eeeeee;
  padding: 40px 20px 40px 20px;
  box-sizing: border-box;
  overflow: hidden;
}

/* 卡片通用样式 */
.card {
  background-color: white;
  border-radius:  $border-radius-lg;
  border: 3px solid #000;
  box-shadow: $shadow-md;
  display: flex;
  flex-direction: column;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px 0;
}
.card-title-with-icon{
  display: flex;
  align-items: center;
  gap: 12px;
}
.title-icon-wrapper{
  width: 36px;
  height: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #eaf3ff;
  border-radius: 8px;
}
.title-icon-wrapper img {
  width: 22px;
  height: 22px;
}

.card-title {
  font-size: 20px;
  font-weight: 500;
  color: #333;
}

.card-content {
  padding: 10px 20px;
  flex-grow: 1;
  display: flex;
  flex-direction: column;
  overflow-y: auto;
}

/* 为“我的待办”卡片内容区添加特定样式 */
.todo-card-content {
  position: relative;
}

/*  新增的表格包裹容器样式 */
.todo-list-wrapper {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
  width: 100%;
}


.actions {
  display: flex;
  gap: 16px;
}

.actions .icon {
  font-size: 16px;
  color: #999;
  cursor: pointer;
}

/* 最近访问空间 */
.recent-workSpace-card {
  margin-bottom: 24px;
}

.recent-workSpace-title {
  font-size: 24px;
  font-weight: bold;
  color: #2874AF;
  padding: 16px 20px 10px;
}

.space-list {
  padding: 0 20px 20px;
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}

.space-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 14px;
  background-color: rgba(255,255,255,1);
  border: 1px solid #e8e8e8;
  border-radius: 5px;
  cursor: pointer;
  box-shadow:  0 2px 6px 0 rgba(0,0,0,0.4);
  transition: border-color 0.3s;
}

.space-item:hover {
  background-color: #f6f6f6;
  transform: translateY(-2px);
}

.space-item .icon {
  width: 40px;
  height: 40px;
  background-color:rgba(254,227,227,1);
  color:  rgba(189,49,36,1);
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  font-size: 14px;
}

.space-item .info .name {
  font-size: 16px;
  color: rgba(16,16,16,1);
}

.space-item .info .members {
  font-size: 12px;
  color: #999;
}

/* 功能卡片网格布局 */
.cards-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  grid-template-rows: 1fr 1fr;
  gap: 24px;
  grid-template-areas:
    "todo attention"
    "activity .";
}
.function-card:nth-child(1) { grid-area: todo; }
.function-card:nth-child(2) { grid-area: attention; }
.function-card:nth-child(3) { grid-area: activity; }
.function-card{
  height: 387px;
}


/* 表格样式 */
.table-header, .table-row {
  display: grid;
  gap: 8px;
  font-size: 13px;
  padding: 10px 0;
  border-bottom: 1px solid #f0f0f0;
  align-items: center;
}

.table-header {
  background-color: #f2f2f2; /* 深灰 */
  border-bottom: none;
  padding: 12px 20px;
  font-weight: 500;
  color: #333;
}

.table-row {
  color: #333;
  padding: 12px 20px;
  border-bottom: none;
}

.table-row:nth-child(even) {
  background-color: #f9f9f9; /* 浅灰色 */
}


.table-row:last-child {
  border-bottom: none;
}
.todo-grid {
  grid-template-columns: 2fr 1fr 1.5fr 1.5fr 1fr;
}
.follow-grid {
  grid-template-columns: 0.5fr 2fr 1.5fr 1fr;
}


/* 空状态 */
.empty-state {
  flex-grow: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 20px 0;
  text-align: center;
  min-height: 150px;
}
.empty-icon-wrapper {
  font-size: 24px;
  width: 50px;
  height: 50px;
  border-radius: 50%;
  border: 2px solid #e0e0e0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #b0b0b0;
  margin-bottom: 16px;
}
.empty-icon-wrapper-round {
  font-size: 16px;
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background-color: #f0f0f0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #b0b0b0;
  margin-bottom: 12px;
}
.empty-text {
  font-size: 14px;
  color: #999;
}


/* 我的动态卡片 */
.activity-item {
  font-size: 14px;
  line-height: 1.6;
}
.activity-header{
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
}
.activity-action-desc {
  color: #333;
  font-weight: 500;
}
.activity-time-ago {
  color: #999;
  font-size: 12px;
}
.activity-workspace-name {
  color: #666;
  font-size: 12px;
  margin-bottom: 8px;
}
.activity-content-detail {
  color: #333;
  font-size: 13px;
  padding-left: 10px;
}
.activity-content-detail strong {
  font-weight: normal;
  color: #2874AF;
}

/* ---  筛选面板样式 --- */
.filter-panel {
  position: absolute;
  top: 0;
  right: 0;
  z-index: 20;

  background-color: white;
  border: 1px solid #e8e8e8;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 16px;
  font-size: 14px;
  height: fit-content;
  max-height: 90%;
  overflow-y: auto;
}
.filter-title {
  font-size: 16px;
  font-weight: 500;
  margin: 0 0 16px 0;
}
.filter-group {
  margin-bottom: 16px;
}
.filter-group:last-child {
  margin-bottom: 0;
}
.filter-label {
  display: block;
  margin-bottom: 8px;
  color: #333;
  font-weight: 500;
}
.filter-select {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #d9d9d9;
  border-radius: 6px;
  font-size: 14px;
}
.filter-options {
  display: flex;
  gap: 16px;
  margin-bottom: 8px;
}
.filter-options label {
  display: flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  font-weight: normal;
}
</style>
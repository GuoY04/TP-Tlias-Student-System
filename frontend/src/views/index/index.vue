<script setup>
import { ref, onMounted, onBeforeUnmount, nextTick } from 'vue'
import { useRouter } from 'vue-router'
import * as echarts from 'echarts'
import {
  empApi, deptListApi, clazzListApi, studentPageApi,
  empGenderApi, empJobApi, studentDegreeApi, studentClazzApi,
  logPageApi
} from '@/api/index'
import { buildLogDesc } from '@/utils/logDesc'

const router = useRouter()
const loginName = ref('')
const currentDate = ref('')

// 顶部问候区
const weekdays = ['日', '一', '二', '三', '四', '五', '六']
const updateTime = () => {
  const now = new Date()
  currentDate.value = `${now.getFullYear()}-${String(now.getMonth()+ 1).padStart(2, '0')}-${String(now.getDate()).padStart(2, '0')}  周${weekdays[now.getDay()]}`
}

// —— 统计卡片 ——
const cards = ref([])

const loadCardData = async () => {
  const [emps, depts, clazzs, students] = await Promise.all([
    empApi(),
    deptListApi(),
    clazzListApi(),
    studentPageApi()
  ])

  cards.value = [
    { label: '员工总数', value:emps.code ? emps.data.length + ' 人' : '-', 
    path: '/emp', color: '#409eff', icon: 'Avatar'},
    { label: '部门总数', value:depts.code ? depts.data.length + ' 个' : '-', 
    path: '/dept', color: '#67c23a', icon: 'HelpFilled'},
    { label: '班级总数', value:clazzs.code ? clazzs.data.length + ' 个' : '-', 
    path: '/clazz', color: '#e6a23c', icon: 'HomeFilled'},
    { label: '学员总数', value:students.code ? students.data.total + ' 人' : '-', 
    path: '/student', color: '#f56c6c', icon: 'UserFilled'},
  ]
}

// —— 图表 ——

const colors = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4']
const genderRef = ref(null)
const jobRef = ref(null)
const degreeRef = ref(null)
const countRef = ref(null)
let genderChart, jobChart, degreeChart, countChart

const initCharts = async () => {
  const [genderRes, jobRes, degreeRes, countRes] = await Promise.all([
    empGenderApi(),
    empJobApi(),
    studentDegreeApi(),
    studentClazzApi()
  ])

  console.log('员工性别统计：', genderRes.data )

  await nextTick()

  // 当前页面员工性别分布图标无法准确输出，待修复。
  // 员工性别分布情况
  if(genderRes.code && genderRef.value){
    genderChart = echarts.init(genderRef.value)
    genderChart.setOption({
      tooltip: { trigger: 'item', formatter: '{b}: {c}人 ({d}%)' },
      series: [{
        type: 'pie', radius: ['40%', '70%'],
        label: { formatter: '{b}\n{d}%', fontSize: 13},
        data: genderRes.data.map((item, i) => ({
          name: item.name, value: item.value,
          itemStyle: { color: ['#6495ED', '#FFDAB9'][i]}
        }))
      }]
    })
  }

  // 员工职位统计
  if(jobRes.code && jobRef.value){
    jobChart = echarts.init(jobRef.value)
    jobChart.setOption({
      tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
      grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
      xAxis: { type: 'category', data: jobRes.data.jobList },
      yAxis: { type: 'value', name: '人数' },
      series: [{
        type: 'bar', barWidth: '50%',
        data: jobRes.data.dataList.map((v, i) => ({
          value: v, itemStyle: { color: colors[i % colors.length], borderRadius: [4, 4, 0, 0] }
        })),
        label: { show: true, position: 'top', fontSize: 12 }
      }]
    })
  }

  // 学员学历分布
  if (degreeRes.code && degreeRef.value) {
    degreeChart = echarts.init(degreeRef.value)
    degreeChart.setOption({
      tooltip: { trigger: 'item', formatter: '{b}: {c}人 ({d}%)' },
      series: [{
        type: 'pie', radius: ['40%', '70%'],
        label: { formatter: '{b}\n{d}%', fontSize: 13 },
        data: degreeRes.data.map((item, i) => ({
          name: item.name, value: item.value,
          itemStyle: { color: colors[i % colors.length] }
        }))
      }]
    })
  }

  // 班级人数统计
  if (countRes.code && countRef.value) {
    countChart = echarts.init(countRef.value)
    countChart.setOption({
      tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
      grid: { left: '3%', right: '4%', bottom: '18%', containLabel: true },
      xAxis: {
        type: 'category', data: countRes.data.clazzList,
        axisLabel: { rotate: 30, interval: 0, fontSize: 11 }
      },
      yAxis: { type: 'value', name: '人数' },
      series: [{
        type: 'bar', barWidth: '45%',
        data: countRes.data.dataList.map((v, i) => ({
          value: v, itemStyle: { color: colors[i % colors.length], borderRadius: [4, 4, 0, 0] }
        })),
        label: { show: true, position: 'top', fontSize: 11 }
      }]
    })
  }
}

// —— 日志仪表盘 ——
const recentlogs = ref([])
const loadLogs = async () => {
  const res = await logPageApi()
  if(res.code) recentlogs.value = res.data.rows
}

const formatLogTime = (time) => {
  if(!time) return ''
  return time.replace('T', ' ').slice(0, 16)
}

// —— 生命周期函数 ——
let timer

onMounted(async () => {
  let loginUser = JSON.parse(localStorage.getItem('loginUser'))
  if(loginUser){
    loginName.value = loginUser?.name || '未知用户'
  }

  updateTime()
  timer = setInterval(updateTime, 60000)

  await Promise.all([loadCardData(), initCharts(), loadLogs()])

  window.addEventListener('resize', ()=>{
    genderChart?.resize()
    jobChart?.resize()
    degreeChart?.resize()
    countChart?.resize()
  })
})

onBeforeUnmount(() => {
  clearInterval(timer);[genderChart, jobChart, degreeChart, countChart]
  .forEach(chart => chart?.dispose())
})

</script>

<template>
  <div class="page-wrapper">
  <div class="dashboard">
    <!-- 欢迎信息 -->
    <span class="greeted">你好，{{ loginName }}！ 
      <span class="datetime">—— {{ currentDate }}</span>
    </span>
    <br><br>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="card-row">
      <el-col :span="6" v-for="card in cards" :key="card.label">
        <el-card
         class="stat-card" 
         :style="{ borderTop: ' 3px solid ' + card.color }"
         shadow="hover" 
         @click="router.push(card.path)"
         >
          <div class="card-body">
            <div class="card-label">{{  card.label }}</div>
            <div class="card-value">{{  card.value }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 分割线 -->
    <div class="divider"></div>

    <!-- 图标区域 2x2 -->
     <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <template #header> 员工性别分布情况： </template>
          <div ref="genderRef" style="height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <template #header> 员工职位统计情况： </template>
          <div ref="jobRef" style="height: 300px"></div>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <template #header> 学员学历分布情况： </template>
          <div ref="degreeRef" style="height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <template #header> 班级人数统计情况： </template>
          <div ref="countRef" style="height: 300px"></div>
        </el-card>
      </el-col>
     </el-row>

     <!-- 分割线 -->
    <div class="divider"></div>

     <!-- 最近操作记录 -->
      <el-card shadow="hover" class="log-card">
        <template #header> 最近操作记录： </template>
          <div v-for="log in recentlogs" :key="log.id" class="log-row">
            <span class="log-operator">{{ log.operateEmpName }}</span>
            <span class="log-desc">{{ buildLogDesc(log) }}</span>
            <span class="log-time">{{ formatLogTime(log.operateTime) }}</span>
          </div>
      </el-card>
  </div>
  </div>

</template>

<style scoped>

.dashboard {
  animation: fadeOutUp 3s ease forwards;
}

.page-wrapper {
  overflow: hidden;
}

.greeted {
  font-size: 35px;
  font-family: '正楷';
  line-height: 60px;
  font-weight: bolder;
  
}

.datetime {
  font-size: 25px;
  float: right;
  margin-left: 50px;
}

.divider {
  height: 0.5px;
  margin: 30px 0;
  background: linear-gradient(
    to right,
    rgba(255, 255, 255, 0) 10%,
    rgba(121, 121, 121, 0.3) 50%,
    rgba(255, 255, 255, 0) 90%
  );
}

.log-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 4px 0;
}

.log-operator {
  font-weight: bold;
  min-width: 80px;
  margin: 0 50px;
}

.log-desc {
  flex: 1;
  color: #606266;
  margin: 0 16px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.log-time {
  color: #909399;
  font-size: 13px;
  margin: 0 50px;
}

@keyframes fadeOutUp {
  0% {
    opacity: 0;
    transform: translateY(25px);
  }

  100% {
    opacity: 1;
    transform: translateY(0px);
  }
}

</style>

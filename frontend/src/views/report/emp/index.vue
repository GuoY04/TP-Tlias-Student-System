<script setup>
import { ref, onMounted, onBeforeUnmount, nextTick } from 'vue'
import * as echarts from 'echarts'
import { empGenderApi, empJobApi } from '@/api/report'

const genderChartRef = ref(null)
const jobChartRef = ref(null)
let genderChart = null
let jobChart = null

// 颜色池
const genderC = ['#6495ED','#FFDAB9']
const colors = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4']

// 初始化性别饼图
const initGenderChart = async () => {
  const res = await empGenderApi()
  if (!res.code) return

  const data = res.data.map((item, i) => ({
    name: item.name,
    value: item.value,
    itemStyle: { color: genderC[i % genderC.length] }
  }))

  await nextTick()
  if (!genderChartRef.value) return

  genderChart = echarts.init(genderChartRef.value)
  genderChart.setOption({
    title: {
      text: '员工性别统计',
      left: 'center',
      top: 10,
      textStyle: { fontSize: 18, fontWeight: 'bold' }
    },
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c}人 ({d}%)'
    },
    series: [
      {
        type: 'pie',
        radius: ['40%', '70%'],
        center: ['50%', '55%'],
        avoidLabelOverlap: false,
        label: {
          show: true,
          formatter: '{b}\n{d}%',
          fontSize: 14
        },
        emphasis: {
          label: { show: true, fontSize: 18, fontWeight: 'bold' }
        },
        data
      }
    ]
  })
}

// 初始化职位柱状图
const initJobChart = async () => {
  const res = await empJobApi()
  if (!res.code) return

  const { jobList, dataList } = res.data

  await nextTick()
  if (!jobChartRef.value) return

  jobChart = echarts.init(jobChartRef.value)
  jobChart.setOption({
    title: {
      text: '员工职位人数统计',
      left: 'center',
      top: 10,
      textStyle: { fontSize: 18, fontWeight: 'bold' }
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'shadow' }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: jobList,
      axisLabel: { fontSize: 13 }
    },
    yAxis: {
      type: 'value',
      name: '人数'
    },
    series: [
      {
        type: 'bar',
        data: dataList.map((val, i) => ({
          value: val,
          itemStyle: {
            color: colors[i % colors.length],
            borderRadius: [4, 4, 0, 0]
          }
        })),
        barWidth: '50%',
        label: {
          show: true,
          position: 'top',
          fontSize: 14
        }
      }
    ]
  })
}

// 自适应
const handleResize = () => {
  genderChart?.resize()
  jobChart?.resize()
}

onMounted(async () => {
  await initGenderChart()
  await initJobChart()
  window.addEventListener('resize', handleResize)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', handleResize)
  genderChart?.dispose()
  jobChart?.dispose()
})
</script>

<template>
  <h1>员工信息统计</h1><br>

  <el-row :gutter="20">
    <el-col :span="12">
      <el-card shadow="hover">
        <div ref="genderChartRef" style="height: 420px"></div>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card shadow="hover">
        <div ref="jobChartRef" style="height: 420px"></div>
      </el-card>
    </el-col>
  </el-row>
</template>

<style scoped>
</style>

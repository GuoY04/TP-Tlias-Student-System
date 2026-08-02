<script setup>
import { ref, onMounted, onBeforeUnmount, nextTick } from 'vue'
import * as echarts from 'echarts'
import { studentDegreeApi, studentCountApi } from '@/api/report'

const degreeChartRef = ref(null)
const countChartRef = ref(null)
let degreeChart = null
let countChart = null

const colors = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4']

// 学历饼图
const initDegreeChart = async () => {
  const res = await studentDegreeApi()
  if (!res.code) return

  const data = res.data.map((item, i) => ({
    name: item.name,
    value: item.value,
    itemStyle: { color: colors[i % colors.length] }
  }))

  await nextTick()
  if (!degreeChartRef.value) return

  degreeChart = echarts.init(degreeChartRef.value)
  degreeChart.setOption({
    title: {
      text: '学员学历统计',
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

// 班级人数柱状图
const initCountChart = async () => {
  const res = await studentCountApi()
  if (!res.code) return

  const { clazzList, dataList } = res.data

  await nextTick()
  if (!countChartRef.value) return

  countChart = echarts.init(countChartRef.value)
  countChart.setOption({
    title: {
      text: '班级人数统计',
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
      data: clazzList,
      axisLabel: {
        fontSize: 12,
        rotate: 30,
        interval: 0
      }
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
        barWidth: '40%',
        label: {
          show: true,
          position: 'top',
          fontSize: 13
        }
      }
    ]
  })
}

const handleResize = () => {
  degreeChart?.resize()
  countChart?.resize()
}

onMounted(async () => {
  await initDegreeChart()
  await initCountChart()
  window.addEventListener('resize', handleResize)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', handleResize)
  degreeChart?.dispose()
  countChart?.dispose()
})
</script>

<template>
  <h1>学员信息统计</h1><br>

  <el-row :gutter="20">
    <el-col :span="12">
      <el-card shadow="hover">
        <div ref="degreeChartRef" style="height: 420px"></div>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card shadow="hover">
        <div ref="countChartRef" style="height: 420px"></div>
      </el-card>
    </el-col>
  </el-row>
</template>

<style scoped>
</style>

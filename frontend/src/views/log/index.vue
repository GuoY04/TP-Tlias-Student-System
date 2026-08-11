<script setup>
import { ref, onMounted } from 'vue'
import { queryPageApi } from '@/api/log'
import { formatLogTime, getResultInfo, getCostTimeInfo, MODULE_MAP, ACTION_MAP } from '@/utils/logDesc'

const logList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const search = async () => {
  const result = await queryPageApi(currentPage.value, pageSize.value)
  if (result.code) {
    console.log(result)
    logList.value = result.data.rows
    total.value = result.data.total
  }
}

onMounted(() => { search() })

const handleSizeChange = () => { search() }
const handleCurrentChange = () => { search() }
</script>

<template>
  <h1>日志信息统计</h1><br>

  <el-table :data="logList" border style="width: 100%">
    <el-table-column type="index" label="序号" width="70" align="center" sortable />
    <el-table-column prop="operateEmpName" label="操作人" width="100" align="center" />
    <el-table-column label="操作时间" width="180" align="center" sortable>
      <template #default="scope">
        {{ formatLogTime(scope.row.operateTime) }}
      </template>
    </el-table-column>
    <el-table-column label="类名" width="120" align="center">
      <template #default="scope">
        {{ MODULE_MAP[(scope.row.className || '').split('.').pop()] || scope.row.className }}
      </template>
    </el-table-column>
    <el-table-column label="方法名" width="120" align="center">
      <template #default="scope">
        {{ ACTION_MAP[scope.row.methodName] || scope.row.methodName }}
      </template>
    </el-table-column>
    <el-table-column prop="methodParams" label="请求参数" min-width="240">
      <template #default="scope">
        <el-tooltip :content="scope.row.methodParams" placement="top">
          <span class="ellipsis-text">{{ scope.row.methodParams != "[]" ? scope.row.methodParams : '无' }}</span>
        </el-tooltip>
      </template>
    </el-table-column>
    <el-table-column label="结果" width="100" align="center">
      <template #default="scope">
        <span :style="{ color: getResultInfo(scope.row.returnValue).color, fontWeight: 'bold' }">
          {{ getResultInfo(scope.row.returnValue).text }}
        </span>
      </template>
    </el-table-column>
    <el-table-column label="耗时" width="130" align="center" sortable>
      <template #default="scope">
        <span :style="{ color: getCostTimeInfo(scope.row.costTime).color, fontWeight: 'bold' }">
          {{ scope.row.costTime }}ms {{ getCostTimeInfo(scope.row.costTime).level }}
        </span>
      </template>
    </el-table-column>
  </el-table>

  <br>

  <el-pagination
    @size-change="handleSizeChange"
    @current-change="handleCurrentChange"
    v-model:current-page="currentPage"
    v-model:page-size="pageSize"
    :page-sizes="[10, 20, 30, 40]"
    layout="total, sizes, prev, pager, next, jumper"
    :total="total"
  />
</template>

<style scoped>
.ellipsis-text {
  display: inline-block;
  max-width: 200px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  vertical-align: middle;
}
</style>

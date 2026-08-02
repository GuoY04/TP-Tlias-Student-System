<script setup>
import { ref, onMounted } from 'vue'
import { queryPageApi } from '@/api/log'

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
    <el-table-column prop="operateTime" label="操作时间" width="190" align="center" sortable  />
    <el-table-column prop="className" label="类名" min-width="260" />
    <el-table-column prop="methodName" label="方法名" width="160" align="center" />
    <el-table-column prop="methodParams" label="请求参数" min-width="240">
      <template #default="scope">
        <el-tooltip :content="scope.row.methodParams" placement="top">
          <span class="ellipsis-text">{{ scope.row.methodParams != "[]" ? scope.row.methodParams : '无' }}</span>
        </el-tooltip>
      </template>
    </el-table-column>
    <el-table-column prop="returnValue" label="返回值" min-width="200">
      <template #default="scope">
        <el-tooltip :content="scope.row.returnValue" placement="top">
          <span class="ellipsis-text">{{ scope.row.returnValue }}</span>
        </el-tooltip>
      </template>
    </el-table-column>
    <el-table-column prop="costTime" label="耗时(ms)" width="90" align="center" sortable />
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

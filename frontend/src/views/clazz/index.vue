<script setup>
import { ref, watch, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { queryPageApi, addApi, queryInfoApi, updateApi, deleteApi } from '@/api/clazz'
import { queryAllApi as queryEmpAllApi } from '@/api/emp'

// 学科列表
const subjects = ref([
  { name: 'Java', value: 1 },
  { name: '前端', value: 2 },
  { name: '大数据', value: 3 },
  { name: 'Python', value: 4 },
  { name: 'Go', value: 5 },
  { name: '嵌入式', value: 6 }
])

// 员工列表（用于选择班主任）
const empList = ref([])

// 搜索表单
const searchForm = ref({
  name: '',
  date: [],
  begin: '',
  end: ''
})

watch(
  () => searchForm.value.date,
  (newValue) => {
    if (newValue && newValue.length === 2) {
      searchForm.value.begin = newValue[0]
      searchForm.value.end = newValue[1]
    } else {
      searchForm.value.begin = ''
      searchForm.value.end = ''
    }
    if (!newValue) {
      searchForm.value.date = []
    }
  }
)

// 班级列表
const clazzList = ref([])

// 分页配置
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 查询
const search = async () => {
  const result = await queryPageApi(
    searchForm.value.name,
    searchForm.value.begin,
    searchForm.value.end,
    currentPage.value,
    pageSize.value
  )
  if (result.code) {
    clazzList.value = result.data.rows
    total.value = result.data.total
  }
}

// 查询所有员工（用于班主任下拉）
const queryAllEmps = async () => {
  const res = await queryEmpAllApi()
  if (res.code) {
    empList.value = res.data
  }
}

onMounted(async () => {
  search()
  queryAllEmps()
})

// 清空搜索
const clear = () => {
  searchForm.value = {
    name: '',
    date: [],
    begin: '',
    end: ''
  }
  search()
}

// 分页处理
const handleSizeChange = () => { search() }
const handleCurrentChange = () => { search() }

// 弹窗控制
const dialogVisible = ref(false)
const dialogTitle = ref('')

// 表单
const clazzFormRef = ref(null)
const clazzForm = ref({
  name: '',
  room: '',
  beginDate: '',
  endDate: '',
  masterId: '',
  subject: ''
})

const formRules = ref({
  name: [
    { required: true, message: '请输入班级名称', trigger: 'blur' }
  ],
  room: [
    { required: true, message: '请输入教室', trigger: 'blur' }
  ],
  beginDate: [
    { required: true, message: '请选择开课时间', trigger: 'change' }
  ],
  endDate: [
    { required: true, message: '请选择结课时间', trigger: 'change' }
  ],
  subject: [
    { required: true, message: '请选择学科', trigger: 'change' }
  ]
})

// 新增
const add = () => {
  dialogTitle.value = '新增班级'
  dialogVisible.value = true
  clazzForm.value = {
    name: '',
    room: '',
    beginDate: '',
    endDate: '',
    masterId: '',
    subject: ''
  }
  clazzFormRef.value?.resetFields()
}

// 编辑
const edit = async (id) => {
  const result = await queryInfoApi(id)
  if (result.code) {
    dialogTitle.value = '编辑班级'
    dialogVisible.value = true
    clazzForm.value = result.data
  }
}

// 保存
const save = async () => {
  clazzFormRef.value.validate(async (valid) => {
    if (!valid) return

    let result
    if (clazzForm.value.id) {
      result = await updateApi(clazzForm.value)
    } else {
      result = await addApi(clazzForm.value)
    }

    if (result.code) {
      ElMessage.success('操作成功')
      dialogVisible.value = false
      search()
    } else {
      ElMessage.error(result.msg)
    }
  })
}

// 删除
const del = (id) => {
  ElMessageBox.confirm('是否确认删除该班级？', '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    const result = await deleteApi(id)
    if (result.code) {
      ElMessage.success('删除成功')
      search()
    }
  })
}
</script>

<template>
  <h1>班级管理</h1>

  <!-- 搜索表单 -->
  <el-form :inline="true" :model="searchForm">
    <el-form-item label="班级名称">
      <el-input v-model="searchForm.name" placeholder="请输入班级名称" />
    </el-form-item>

    <el-form-item label="结课时间">
      <el-date-picker
        v-model="searchForm.date"
        type="daterange"
        range-separator="至"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        value-format="YYYY-MM-DD"
      />
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="search">查询</el-button>
      <el-button @click="clear">清空</el-button>
    </el-form-item>
  </el-form>

  <!-- 操作按钮 -->
  <el-button type="primary" @click="add" style="float: right;">+ 新增班级</el-button>

  <br><br>

  <!-- 表格 -->
  <el-table :data="clazzList" border style="width: 100%">
    <el-table-column type="index" label="序号" width="70" align="center" />
    <el-table-column prop="name" label="班级名称" align="center" />
    <el-table-column prop="room" label="教室" width="100" align="center" />
    <el-table-column prop="beginDate" label="开课时间" width="120" align="center" />
    <el-table-column prop="endDate" label="结课时间" width="120" align="center" />
    <el-table-column prop="masterName" label="班主任" width="120" align="center" />
    <el-table-column prop="status" label="状态" width="100" align="center" />
    <el-table-column prop="updateTime" label="最后操作时间" width="190" align="center" />
    <el-table-column label="操作" fixed="right" width="180" align="center">
      <template #default="scope">
        <el-button size="small" type="primary" @click="edit(scope.row.id)">编辑</el-button>
        <el-button size="small" type="danger" @click="del(scope.row.id)">删除</el-button>
      </template>
    </el-table-column>
  </el-table>

  <br>

  <!-- 分页 -->
  <el-pagination
    @size-change="handleSizeChange"
    @current-change="handleCurrentChange"
    v-model:current-page="currentPage"
    v-model:page-size="pageSize"
    :page-sizes="[10, 20, 30, 40]"
    layout="total, sizes, prev, pager, next, jumper"
    :total="total"
  />

  <!-- 新增/编辑弹窗 -->
  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="40%">
    <el-form ref="clazzFormRef" :model="clazzForm" :rules="formRules" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="班级名称" prop="name">
            <el-input v-model="clazzForm.name" placeholder="请输入班级名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="教室" prop="room">
            <el-input v-model="clazzForm.room" placeholder="请输入教室" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开课时间" prop="beginDate">
            <el-date-picker
              v-model="clazzForm.beginDate"
              type="date"
              style="width: 100%"
              placeholder="选择日期"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="结课时间" prop="endDate">
            <el-date-picker
              v-model="clazzForm.endDate"
              type="date"
              style="width: 100%"
              placeholder="选择日期"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="班主任" prop="masterId">
            <el-select v-model="clazzForm.masterId" placeholder="请选择班主任" style="width: 100%" clearable>
              <el-option
                v-for="emp in empList"
                :key="emp.id"
                :label="emp.name"
                :value="emp.id"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学科" prop="subject">
            <el-select v-model="clazzForm.subject" placeholder="请选择学科" style="width: 100%">
              <el-option
                v-for="sub in subjects"
                :key="sub.value"
                :label="sub.name"
                :value="sub.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<style scoped>
</style>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { queryPageApi, addApi, queryInfoApi, updateApi, deleteApi, violationApi } from '@/api/stu'
import { queryAllApi as queryClazzAllApi } from '@/api/clazz'

// 学历列表
const degrees = ref([
  { name: '初中', value: 1 },
  { name: '高中', value: 2 },
  { name: '大专', value: 3 },
  { name: '本科', value: 4 },
  { name: '硕士', value: 5 },
  { name: '博士', value: 6 }
])

// 性别列表
const genders = ref([
  { name: '男', value: 1 },
  { name: '女', value: 2 }
])

// 班级列表（搜索 & 表单共用）
const clazzList = ref([])

// 搜索表单
const searchForm = ref({
  name: '',
  degree: '',
  clazzId: ''
})

// 学员列表
const stuList = ref([])

// 分页配置
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 查询
const search = async () => {
  const result = await queryPageApi(
    searchForm.value.name,
    searchForm.value.degree,
    searchForm.value.clazzId,
    currentPage.value,
    pageSize.value
  )
  if (result.code) {
    stuList.value = result.data.rows
    total.value = result.data.total
  }
}

// 查询所有班级
const queryAllClazzs = async () => {
  const res = await queryClazzAllApi()
  if (res.code) {
    clazzList.value = res.data
  }
}

onMounted(async () => {
  search()
  queryAllClazzs()
})

// 清空搜索
const clear = () => {
  searchForm.value = { name: '', degree: '', clazzId: '' }
  search()
}

// 分页处理
const handleSizeChange = () => { search() }
const handleCurrentChange = () => { search() }

// 学历显示
const degreeName = (val) => {
  const found = degrees.value.find(d => d.value === val)
  return found ? found.name : ''
}

// 性别显示
const genderName = (val) => {
  return val === 1 ? '男' : '女'
}

// 弹窗控制
const dialogVisible = ref(false)
const dialogTitle = ref('')

// 表单
const stuFormRef = ref(null)
const stuForm = ref({
  name: '',
  no: '',
  gender: '',
  phone: '',
  degree: '',
  clazzId: '',
  idCard: '',
  isCollege: '',
  address: '',
  graduationDate: ''
})

const formRules = ref({
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  no: [
    { required: true, message: '请输入学号', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1\d{10}$/, message: '请输入正确的手机号格式', trigger: 'blur' }
  ],
  degree: [
    { required: true, message: '请选择学历', trigger: 'change' }
  ],
  clazzId: [
    { required: true, message: '请选择班级', trigger: 'change' }
  ]
})

// 新增
const add = () => {
  dialogTitle.value = '新增学员'
  dialogVisible.value = true
  stuForm.value = {
    name: '',
    no: '',
    gender: '',
    phone: '',
    degree: '',
    clazzId: '',
    idCard: '',
    isCollege: '',
    address: '',
    graduationDate: ''
  }
  stuFormRef.value?.resetFields()
}

// 编辑
const edit = async (id) => {
  const result = await queryInfoApi(id)
  if (result.code) {
    dialogTitle.value = '编辑学员'
    dialogVisible.value = true
    stuForm.value = result.data
  }
}

// 保存
const save = async () => {
  stuFormRef.value.validate(async (valid) => {
    if (!valid) return

    let result
    if (stuForm.value.id) {
      result = await updateApi(stuForm.value)
    } else {
      result = await addApi(stuForm.value)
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

// 删除（支持批量）
const selectedIds = ref([])

const handleSelectionChange = (selection) => {
  selectedIds.value = selection.map(item => item.id)
}

const del = (id) => {
  const ids = id !== undefined ? id : selectedIds.value.join(',')
  if (!ids || (Array.isArray(ids) && ids.length === 0) || ids === '') {
    ElMessage.info('请选择要删除的学员')
    return
  }

  ElMessageBox.confirm('是否确认删除该学员？', '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    const result = await deleteApi(ids)
    if (result.code) {
      ElMessage.success('删除成功')
      search()
    }
  })
}

// 违纪处理
const violationDialogVisible = ref(false)
const violationForm = ref({ id: '', score: '' })

const handleViolation = (id) => {
  violationForm.value = { id, score: '' }
  violationDialogVisible.value = true
}

const submitViolation = async () => {
  if (!violationForm.value.score || violationForm.value.score <= 0) {
    ElMessage.warning('请输入有效的扣分')
    return
  }
  const result = await violationApi(violationForm.value.id, violationForm.value.score)
  if (result.code) {
    ElMessage.success('违纪处理成功')
    violationDialogVisible.value = false
    search()
  }
}
</script>

<template>
  <h1>学员管理</h1>

  <!-- 搜索表单 -->
  <el-form :inline="true" :model="searchForm">
    <el-form-item label="姓名">
      <el-input v-model="searchForm.name" placeholder="请输入姓名" />
    </el-form-item>

    <el-form-item label="学历">
      <el-select v-model="searchForm.degree" placeholder="请选择学历" clearable style="width: 120px">
        <el-option
          v-for="d in degrees"
          :key="d.value"
          :label="d.name"
          :value="d.value"
        />
      </el-select>
    </el-form-item>

    <el-form-item label="班级">
      <el-select v-model="searchForm.clazzId" placeholder="请选择班级" clearable style="width: 160px">
        <el-option
          v-for="c in clazzList"
          :key="c.id"
          :label="c.name"
          :value="c.id"
        />
      </el-select>
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="search">查询</el-button>
      <el-button @click="clear">清空</el-button>
    </el-form-item>
  </el-form>

  <!-- 操作按钮 -->
  <el-button type="primary" @click="add" style="float: right;margin-left: 10px;">+ 新增学员</el-button>
  <el-button type="danger" @click="del" style="float: right;">- 批量删除</el-button>

  <br><br>

  <!-- 表格 -->
  <el-table
    :data="stuList"
    border
    style="width: 100%"
    @selection-change="handleSelectionChange"
  >
    <el-table-column type="selection" width="55" align="center" />
    <el-table-column type="index" label="序号" width="70" align="center" />
    <el-table-column prop="name" label="姓名" width="100" align="center" />
    <el-table-column prop="no" label="学号" width="140" align="center" />
    <el-table-column label="性别" width="70" align="center">
      <template #default="scope">
        {{ genderName(scope.row.gender) }}
      </template>
    </el-table-column>
    <el-table-column prop="phone" label="手机号" width="130" align="center" />
    <el-table-column label="学历" width="80" align="center">
      <template #default="scope">
        {{ degreeName(scope.row.degree) }}
      </template>
    </el-table-column>
    <el-table-column label="院校学生" width="90" align="center">
      <template #default="scope">
        {{ scope.row.isCollege === 1 ? '是' : '否' }}
      </template>
    </el-table-column>
    <el-table-column prop="clazzName" label="班级" width="150" align="center" />
    <el-table-column prop="graduationDate" label="毕业时间" width="120" align="center" />
    <el-table-column prop="violationCount" label="违纪次数" width="90" align="center" />
    <el-table-column prop="violationScore" label="违纪扣分" width="90" align="center" />
    <el-table-column prop="updateTime" label="最后操作时间" width="190" align="center" />
    <el-table-column label="操作" fixed="right" width="230" align="center">
      <template #default="scope">
        <el-button size="small" type="primary" @click="edit(scope.row.id)">编辑</el-button>
        <el-button size="small" @click="handleViolation(scope.row.id)">违纪</el-button>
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
  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="45%">
    <el-form ref="stuFormRef" :model="stuForm" :rules="formRules" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="姓名" prop="name">
            <el-input v-model="stuForm.name" placeholder="请输入姓名" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学号" prop="no">
            <el-input v-model="stuForm.no" placeholder="请输入学号" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-select v-model="stuForm.gender" placeholder="请选择性别" style="width: 100%">
              <el-option
                v-for="g in genders"
                :key="g.value"
                :label="g.name"
                :value="g.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号" prop="phone">
            <el-input v-model="stuForm.phone" placeholder="请输入手机号" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="学历" prop="degree">
            <el-select v-model="stuForm.degree" placeholder="请选择学历" style="width: 100%">
              <el-option
                v-for="d in degrees"
                :key="d.value"
                :label="d.name"
                :value="d.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班级" prop="clazzId">
            <el-select v-model="stuForm.clazzId" placeholder="请选择班级" style="width: 100%">
              <el-option
                v-for="c in clazzList"
                :key="c.id"
                :label="c.name"
                :value="c.id"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="身份证号">
            <el-input v-model="stuForm.idCard" placeholder="请输入身份证号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="院校学生">
            <el-select v-model="stuForm.isCollege" placeholder="请选择" style="width: 100%" clearable>
              <el-option label="是" :value="1" />
              <el-option label="否" :value="0" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="联系地址">
            <el-input v-model="stuForm.address" placeholder="请输入联系地址" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="毕业时间">
            <el-date-picker
              v-model="stuForm.graduationDate"
              type="date"
              style="width: 100%"
              placeholder="选择日期"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
            />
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

  <!-- 违纪处理弹窗 -->
  <el-dialog v-model="violationDialogVisible" title="违纪处理" width="30%">
    <el-form label-width="100px">
      <el-form-item label="扣除分数">
        <el-input-number
          v-model="violationForm.score"
          :min="1"
          :max="100"
          placeholder="请输入扣分"
        />
      </el-form-item>
    </el-form>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="violationDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitViolation">确定</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<style scoped>
</style>

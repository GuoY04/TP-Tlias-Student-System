<script setup>
import { ref, onMounted } from 'vue'
import { queryAllApi, addDeptApi, queryInfoApi, updateDeptApi, deleteDeptApi } from '@/api/dept';
import { ElButton, ElForm, ElMessage, ElMessageBox } from 'element-plus';

const deptList = ref([]);

const queryAll = async () => {
  const res = await queryAllApi()
  deptList.value = res.data
}

onMounted(() => {
  queryAll()
})

const formTitle = ref('')

//添加部门
const add = () => {
  console.log('添加部门')
  formTitle.value = '添加部门'
  showDialog.value = true
  deptForm.value = { name:'' }
}

// 新增部门对话框的状态
const showDialog = ref(false)

const deptForm = ref({ name:'' })

const formRules = ref({
  name: [
    { required: true, message: '请输入部门名称', trigger: 'blur' },
    { min: 2, max: 10, message: '长度在 2 到 10 个字符', trigger: 'blur' }
  ]
})

const formLabelWidth = ref('120px')

const deptFormRef = ref(null)

const resetForm = () => {
  deptFormRef.value.resetFields()
}

const save = async () => {
  await deptFormRef.value.validate(async valid => {
    if (!valid) return
    let result = null
    if(deptForm.value.id){
      result = await updateDeptApi(deptForm.value) // 更新部门时，id不为空
    }else {
      result = await addDeptApi(deptForm.value) // 添加部门时，id为空
    }
    // 提交表单
    if(result.code){
      ElMessage.success('操作成功')
      showDialog.value = false
      resetForm()
      queryAll()
    }else{
      ElMessage.error(result.msg)
    }
  })
}

//编辑部门
const handleEdit = async (id) => {
  formTitle.value = '编辑部门'
  showDialog.value = true
  deptForm.value = { name:'' }
  const result = await queryInfoApi(id)
  console.log(result)
  if(result.code){
    deptForm.value = result.data
  }
}

//删除部门
const handleDelete = (id) => {
  ElMessageBox.confirm('是否确认删除该部门？', '提示',{
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    const result = await deleteDeptApi(id)
    if(result.code){
      ElMessage.success('删除成功')
      queryAll()
    }
  })
}

</script>

<template>
  <h1>部门管理</h1>

  <!-- 新增按钮 -->
  <el-button type="primary" @click="add()" style="float: right;"> + 添加部门</el-button>
  <br><br>

  <!-- 部门列表 -->
  <el-table :data="deptList" border style="width: 100%">
    <el-table-column type="index" label="序号" width="100" align="center" />
    <el-table-column prop="name" label="部门名称" width="300" align="center" />
    <el-table-column prop="updateTime" label="最后修改时间" width="300" align="center" />
    <el-table-column fixed="right" label="操作" align="center">
      <template #default="scope">
        <el-button size="small" @click="handleEdit(scope.row.id)">修改</el-button>
        <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
      </template>
    </el-table-column>
  </el-table>

  <!-- 新增弹窗 -->
  <el-dialog v-model="showDialog" :title="formTitle" width="30%" @close="resetForm">
    
    <el-form :model="deptForm" :rules="formRules" ref="deptFormRef">
      <el-form-item label="部门名称" prop="name" label-width="80px">
        <el-input v-model="deptForm.name" placeholder="请输入部门名称" autocomplete="off" />
      </el-form-item>
    </el-form>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="showDialog = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </span>
    </template>

  </el-dialog>

</template>

<style scoped>

</style>

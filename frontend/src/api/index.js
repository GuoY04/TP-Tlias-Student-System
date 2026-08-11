import request from '@/utils/request'

// 数据总览接口
export const empApi = () => request.get('/emps/list')
export const deptListApi = () => request.get('/depts')
export const clazzListApi = () => request.get('/clazzs/list')
export const studentPageApi = () => request.get('/students?page=1&pageSize=1')

// 图表数据接口
// 员工性别统计
export const empGenderApi = () => request.get('/report/empGenderData')
// 员工职位人数统计
export const empJobApi = () => request.get('/report/empJobData')
// 学员学历统计
export const studentDegreeApi = () => request.get('/report/studentDegreeData')
// 班级人数统计
export const studentClazzApi = () => request.get('/report/studentClazzData')

// 最近日志接口
export const logPageApi = () => request.get('/log/page?page=1&pageSize=10')


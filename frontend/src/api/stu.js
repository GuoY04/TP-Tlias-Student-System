import request from '@/utils/request'

// 分页条件查询学员列表
export const queryPageApi = (name, degree, clazzId, page, pageSize) =>
    request.get(`/students?name=${name || ''}&degree=${degree || ''}&clazzId=${clazzId || ''}&page=${page}&pageSize=${pageSize}`)

// 添加学员
export const addApi = (data) => request.post('/students', data)

// 根据ID查询学员
export const queryInfoApi = (id) => request.get(`/students/${id}`)

// 修改学员
export const updateApi = (data) => request.put('/students', data)

// 删除学员（批量）
export const deleteApi = (ids) => request.delete(`/students/${ids}`)

// 违纪处理
export const violationApi = (id, score) => request.put(`/students/violation/${id}/${score}`)

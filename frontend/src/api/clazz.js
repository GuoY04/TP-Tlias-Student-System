import request from '@/utils/request'

// 分页条件查询班级列表
export const queryPageApi = (name, begin, end, page, pageSize) =>
    request.get(`/clazzs?name=${name}&begin=${begin}&end=${end}&page=${page}&pageSize=${pageSize}`)

// 添加班级
export const addApi = (data) => request.post('/clazzs', data)

// 根据ID查询班级
export const queryInfoApi = (id) => request.get(`/clazzs/${id}`)

// 修改班级
export const updateApi = (data) => request.put('/clazzs', data)

// 删除班级
export const deleteApi = (id) => request.delete(`/clazzs/${id}`)

// 查询所有班级
export const queryAllApi = () => request.get('/clazzs/list')

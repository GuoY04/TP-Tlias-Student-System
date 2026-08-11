export const MODULE_MAP = {
    'EmpController':        '员工',
    'DeptController':       '部门',
    'ClazzController':      '班级',
    'StudentController':    '学员',
    'LoginController':      '系统',
    'LogController':        '日志',
    'ReportController':     '报表',
}

export const ACTION_MAP = {
    'add':              '添加了',
    'del':              '删除了',
    'upd':              '修改了',
    'update':           '修改了',
    'updVio':           '违纪处理了',
    'userLogin':        '登录了',
    'QueryAll':         '查询了',
    'page':             '查询了',
    'query':            '查询了',
    'queryById':        '查询了',
    'selId':            '查询了',
    'list':             '查询了',
    'empGender':        '查询了',
    'empJob':           '查询了',
    'studentDegree':    '查询了',
    'studentClazz':     '查询了',
   }

const extractName = (paramsStr) => {
    if(!paramsStr) return ' null '
    const match = paramsStr.match(/name=([^,)\]]+)/)
    return match ? match[1].trim() : null
}

export const buildLogDesc = (log) => {
    const controller = (log.className || '').split('.').pop()
    const module = MODULE_MAP[controller] || controller
    const action = ACTION_MAP[log.methodName] || log.methodName
    const name = extractName(log.methodParams)

    console.log('log数据：', log)
    console.log('name数据：', name)

    if(['add', 'upd', 'update', 'updVio'].includes(log.methodName)) {
        return name ? `${action}${module}「${name}」` : `${action}${module}`
    }
    return `${action}${module}`
}

// 2026-08-04T16:26:50 -> 2026-08-04 16:26
export const formatLogTime = (time) => {
    if (!time) return ''
    return time.replace('T', ' ').slice(0, 16)
}

// returnValue 形如: "code=1, msg=success," 或 "Null"
export const getResultInfo = (returnValue) => {
    const match = (returnValue || '').match(/code=(\d)/)
    if (!match) {
        return { text: '未知', color: '#909399' }   // 解析不到 code
    }
    return match[1] === '1'
        ? { text: '成功', color: '#67c23a' }        // 绿色
        : { text: '失败', color: '#f56c6c' }        // 红色
}

// 阈值表（ms），顺序必须从小到大
const COST_TIME_LEVELS = [
    { max: 100,      level: '优秀',     color: '#67c23a' },  // 🟢 < 100ms
    { max: 200,      level: '良好',     color: '#95d475' },  // 🟢 100 ~ 200
    { max: 500,      level: '可接受',   color: '#e6a23c' },  // 🟡 200 ~ 500
    { max: 1000,     level: '需关注',   color: '#eb9e05' },  // 🟠 500 ~ 1s
    { max: 3000,     level: '缓慢',     color: '#f56c6c' },  // 🔴 1s ~ 3s
    { max: Infinity, level: '超时',     color: '#c0392b' },  // 🔴 > 3s
]

export const getCostTimeInfo = (costTime) => {
    const time = Number(costTime) || 0
    return COST_TIME_LEVELS.find(item => time < item.max)
}


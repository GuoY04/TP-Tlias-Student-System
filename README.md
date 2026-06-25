# Tlias 智能学习辅助系统 - 后台管理系统

教学机构后台管理系统，支持部门、员工、班级、学员的 CRUD 管理，提供数据统计报表和操作日志审计功能。

## 技术栈

### 后端

- **框架**: Spring Boot 3.2.10 / Java 17
- **ORM**: MyBatis + PageHelper 分页插件
- **数据库**: MySQL
- **认证**: JWT (jjwt 0.12.6)
- **存储**: 阿里云 OSS 文件上传
- **AOP**: 方法耗时统计、操作日志记录

### 前端

- **框架**: Vue 3 (Composition API + `<script setup>`)
- **构建**: Vite 3
- **UI**: Element Plus
- **路由**: Vue Router 4 (createWebHistory)
- **HTTP**: Axios

## 项目结构

```
backend/                          # Spring Boot 后端
├── src/main/java/com/itheima/
│   ├── controller/               # REST API 接口层
│   │   ├── DeptController.java   # 部门管理
│   │   ├── EmpController.java    # 员工管理
│   │   ├── ClazzController.java  # 班级管理
│   │   ├── StudentController.java # 学员管理
│   │   ├── LoginController.java  # 登录认证
│   │   ├── ReportController.java # 数据报表
│   │   ├── LogController.java    # 操作日志
│   │   └── UploadController.java # 文件上传
│   ├── service/                  # 业务逻辑层
│   │   └── Impl/                 # 实现类
│   ├── mapper/                   # MyBatis 数据访问层
│   ├── pojo/                     # 实体类与参数封装
│   │   ├── param/                # 查询参数封装
│   │   ├── Dept.java / Emp.java / Clazz.java / Student.java
│   │   ├── Result.java           # 统一响应封装
│   │   └── PageResult.java       # 分页结果封装
│   ├── config/                   # 配置类 (WebMvcConfigurer)
│   ├── filter/                   # Filter 认证实现 (注释状态)
│   ├── interceptor/              # Interceptor 认证实现 (注释状态)
│   ├── aop/                      # AOP 切面
│   ├── Util/                     # 工具类
│   └── TliasWebManagementApplication.java # 启动类
├── src/main/resources/
│   ├── application.yml           # 应用配置
│   ├── mapper/                   # MyBatis XML 映射
│   └── logback.xml               # 日志配置
└── pom.xml

frontend/                         # Vue 3 前端
├── src/
│   ├── api/                      # API 请求封装
│   ├── router/                   # 路由配置
│   ├── views/                    # 页面组件
│   │   ├── layout/               # 主布局 (侧边栏菜单)
│   │   ├── login/                # 登录页
│   │   ├── dept/                 # 部门管理
│   │   ├── emp/                  # 员工管理
│   │   ├── clazz/                # 班级管理
│   │   ├── stu/                  # 学员管理
│   │   ├── report/               # 数据统计
│   │   └── log/                  # 日志统计
│   └── utils/                    # Axios 实例
├── vite.config.js                # Vite 配置 (代理 /api → :8080)
└── package.json
```

## 快速开始

### 环境要求

- Java 17+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

### 1. 启动后端

```sh
# 创建数据库
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS tlias;"

# 构建并启动 (默认端口 8080)
cd backend
mvn spring-boot:run
```

### 2. 启动前端

```sh
cd frontend
npm install
npm run dev    # 默认端口 5173
```

前端开发服务器通过 Vite 代理将 `/api` 请求转发到 `http://localhost:8080`。

### 3. 访问

- 前端页面: `http://localhost:5173`
- 后端 API: `http://localhost:8080`

## API 概览

| 模块 | 路径 | 说明 |
|------|------|------|
| 部门管理 | `/depts` | 查询/新增/修改/删除 |
| 员工管理 | `/emps` | 分页查询/新增/修改/删除 |
| 班级管理 | `/clazz` | 基础 CRUD |
| 学员管理 | `/students` | 基础 CRUD |
| 登录认证 | `/login` | JWT 令牌生成 |
| 数据报表 | `/report` | 员工/学员统计 |
| 操作日志 | `/log` | 日志查询 |
| 文件上传 | `/upload` | 阿里云 OSS 上传 |

## 认证说明

系统使用 JWT 令牌进行身份认证。登录接口返回令牌后，后续请求需在请求头中携带 `token` 字段。

当前项目中实现了两套认证机制（均处于注释状态）：
- `TokenFilter`: 基于 Servlet Filter
- `TokenInterceptor`: 基于 Spring MVC HandlerInterceptor

需取消注释并配置其中一种以启用认证。

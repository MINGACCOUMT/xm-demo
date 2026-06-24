# 东软颐养中心管理系统（yyzx）

基于 **Spring Boot + Thymeleaf + MyBatis-Plus + Layui** 的服务端渲染（SSR）单体应用，覆盖入住管理、床位管理、护理管理、健康管家、客户管理、用户管理等功能。

> 本项目按作业要求采用 Spring Boot 自带的 **Thymeleaf** 模板引擎（原资料为 Vue3 前后端分离方案，已调整）。

---

## 一、技术栈

| 层 | 技术 | 版本 |
|----|------|------|
| 后端框架 | Spring Boot | 2.7.17 |
| 模板引擎 | Thymeleaf | Spring Boot 自带 |
| ORM | MyBatis-Plus | 3.5.1 |
| 数据库 | MySQL | 8.x |
| 连接池 | Druid | 1.2.8 |
| 接口文档 | Springfox Swagger2 + swagger-bootstrap-ui | 2.9.2 / 1.9.6 |
| 简化代码 | Lombok | 1.18.30 |
| 前端 UI | Layui（已内置）| 2.9.x |
| 鉴权 | Session + 拦截器 | — |

---

## 二、目录结构

```
yyzx/
├── pom.xml                          # Maven 依赖（Spring Boot 2.7.17 + Thymeleaf + MyBatis-Plus ...）
├── sql/yyzx.sql                     # 建库建表 + 种子数据脚本
├── 东软颐养中心-设计文档.md          # 完整设计文档
└── src/main/
    ├── java/com/neuedu/yyzx/
    │   ├── YyzxApplication.java     # 启动入口
    │   ├── config/                  # 配置（WebMvc/MybatisPlus/Swagger）
    │   ├── interceptor/             # 登录拦截器
    │   ├── handler/                 # 全局异常
    │   ├── utils/ResultVo.java      # 统一响应封装
    │   ├── pojo/  vo/  dto/         # 实体 / 视图对象 / 入参
    │   ├── mapper/                  # MyBatis-Plus Mapper
    │   ├── service/(impl/)          # 业务层
    │   └── controller/             # 控制器（@Controller 渲染页面 + @ResponseBody JSON）
    └── resources/
        ├── application.properties   # 配置（端口9999、Thymeleaf、数据源、逻辑删除）
        ├── mapper/                  # Mapper XML
        ├── templates/               # Thymeleaf 模板（按模块分目录）
        └── static/                  # 静态资源（layui / css / js）
```

---

## 三、环境要求

- **JDK** 1.8（或 11，本项目已用 JDK 11 编译验证通过）
- **Maven** 3.5+
- **MySQL** 8.x

---

## 四、快速开始

### 1. 初始化数据库

```bash
mysql -u root -p < sql/yyzx.sql
```

脚本会自动创建 `yyzx` 库、18 张表及种子数据（角色、菜单、管理员、示例房间/床位/客户等）。

### 2. 修改数据库连接（如需）

编辑 `src/main/resources/application.properties`：

```properties
spring.datasource.username=root
spring.datasource.password=123456        # 改成你的 MySQL 密码
spring.datasource.url=jdbc:mysql://localhost:3306/yyzx?...
```

### 3. 编译打包运行

```bash
# 方式一：命令行
mvn -DskipTests package
java -jar target/yyzx-0.0.1-SNAPSHOT.jar

# 方式二：IDEA
直接运行 YyzxApplication.java
```

### 4. 访问系统

浏览器打开：**http://localhost:9999/yyzx/login**

### 5. 演示账号

| 角色 | 账号 | 密码 |
|------|------|------|
| 系统管理员 | `admin` | `admin` |
| 健康管家 | `nurse` | `nurse` |

> 两类角色看到的左侧菜单不同（菜单由数据库 `menu` + `rolemenu` 按角色驱动，Thymeleaf 在服务端渲染）。

### 6. 接口文档（Swagger）

启动后访问：**http://localhost:9999/yyzx/doc.html**

### 7. Docker 部署（推荐：一键起 MySQL + 应用）

已发布镜像到阿里云容器镜像服务，可直接拉取运行：

```bash
# 方式一：docker compose 一键启动整套（MySQL 8 自动建库 + 初始化种子数据 + 应用）
docker compose up -d
# 访问 http://localhost:9999/yyzx/login （admin/admin）

# 停止并清理
docker compose down            # 保留数据卷
docker compose down -v         # 连同数据卷一并删除
```

```bash
# 方式二：单独拉取应用镜像（需自行提供 MySQL，并设环境变量）
docker pull registry.cn-hangzhou.aliyuncs.com/koramkoin/xm-demo:1.0.0
docker run -d -p 9999:9999 \
  -e SPRING_DATASOURCE_URL='jdbc:mysql://<你的MySQL地址>:3306/yyzx?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true' \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=123456 \
  --name yyzx-app \
  registry.cn-hangzhou.aliyuncs.com/koramkoin/xm-demo:1.0.0
```

> 镜像地址：`registry.cn-hangzhou.aliyuncs.com/koramkoin/xm-demo`（标签 `1.0.0` / `latest`）
> `docker-compose.yml` 已将 `sql/yyzx.sql` 挂载到 MySQL 的 `docker-entrypoint-initdb.d/`，首启自动建库建表 + 写入演示账号与示例数据。

---

## 五、功能模块

| 模块 | 页面路径 | 说明 |
|------|----------|------|
| 登录 | `/login` | 账号密码登录，写 Session |
| 床位管理 | `/bed/bedMap`、`/bed/bedManage` | 床位示意图（空闲/占用可视化）、床位与房间维护 |
| 护理管理 | `/nurse/nurseItem`、`/nurse/nurseLevel`、`/nurse/nurseRecord` | 护理项目、护理级别及项目配置、护理记录 |
| 健康管家 | `/health/dailyNurse`、`/health/serviceCare`、`/health/serviceCustomerSetting` | 日常护理录入、服务关注（购买/续费）、服务对象设置 |
| 客户管理 | `/customer/checkin`、`/checkout`、`/outRecords`、`/meal`、`/preference` | 入住登记、退住审批、外出审批、膳食日历、饮食喜好 |
| 用户管理 | `/user/list` | 系统用户维护（增删改查、分页） |
| 菜单管理 | `/menu/list` | 菜单树维护（增删改、父菜单选择），驱动侧边栏与权限 |

---

## 六、关键设计说明

- **页面渲染 + AJAX 混合**：页面骨架由 Thymeleaf 渲染（`@Controller` 返回视图名）；分页表格、增删改等通过 Layui table 异步请求 `@ResponseBody` JSON 接口，统一返回 `ResultVo`。
- **鉴权**：`LoginInterceptor` 校验 Session 登录态，未登录重定向到 `/login`（AJAX 请求返回 401 JSON）。
- **密码加密**：密码采用 MD5 加盐存储（盐前缀 `yyzx_`，见 `MD5Util`），登录时对输入加盐 MD5 后比对；种子数据已存密文（明文仍为 `admin`/`nurse`）。
- **动态菜单**：登录时按角色查询 `menu`/`rolemenu` 构建菜单树存入 Session，主框架侧边栏用 Thymeleaf `th:each` 渲染，实现菜单级权限。
- **逻辑删除**：全表 `is_deleted` 字段 + MyBatis-Plus `@TableLogic`，删除为软删除。
- **分页**：MyBatis-Plus 分页插件，前端 Layui table `parseData` 映射 `ResultVo<Page>` → `{code,msg,count,data}`。

---

## 七、与原资料的差异

| 项 | 原资料 | 本项目 |
|----|--------|--------|
| 前端 | Vue3 + Vuex + Element Plus + Axios | **Thymeleaf + Layui + jQuery** |
| 鉴权 | JWT Token | **Session + 拦截器** |
| 架构 | 前后端分离 | **服务端渲染单体** |
| 打包 | JAR（后端）+ 前端工程 | **单一 JAR** |

后端的数据库设计、POJO/Service/Mapper 分层、ResultVo、逻辑删除、MyBatis-Plus 等与原资料一致，可直接对照学习。

---

*本项目已通过 `mvn package` 编译打包验证，可直接运行。*

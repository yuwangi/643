# Intelligent Check-in System (智能签到系统)

本项目是一个基于 Java (Spring Boot) 和 Vue 3 (WindiCSS) 开发的中级难度智能签到系统，适合作为企业级 Java 课程作业。

## 核心特性
- **双端管理**：区分教师 (Admin) 和学生 (Student) 权限。
- **动态签到码**：教师可创建带时效性的签到活动，生成 8 位随机签到码（大屏展示）。
- **现代化 UI**：基于 WindiCSS 的响应式设计，采用 Glassmorphism (毛玻璃效果) 和渐变风格，交互流畅。
- **安全性**：基于 JWT (JSON Web Token) 的认证机制。

## 技术栈
- **后端**：Java 11, Spring Boot 2.7.x, Spring Data JPA, MySQL, JJWT.
- **前端**：Vue 3, Vite, WindiCSS, Axios, Vue Router.

## Docker 快速启动 (推荐)

无需配置本地环境，一键启动所有服务。

1. 确保已安装 **Docker** 和 **Docker Compose**。
2. 在项目根目录下执行启动命令：
   ```bash
   docker compose up --build -d
   ```
3. 等待容器启动完成后，访问应用：
   - **前端页面**: [http://localhost:3000](http://localhost:3000)
   - **后端 API**: [http://localhost:8081](http://localhost:8081)

## 本地开发运行

### 1. 数据库准备
- 确保本地安装了 MySQL 5.7+。
- 执行根目录下的 `init.sql` 脚本，或者手动创建数据库 `checkin_system`。
- 数据库默认配置：`root` / `root` (可在 `backend/src/main/resources/application.properties` 修改)。

### 2. 启动后端 (Backend)
```bash
cd backend
mvn clean spring-boot:run
```
后端运行在 `http://localhost:8080`。

### 3. 启动前端 (Frontend)
```bash
cd frontend
npm install
npm run dev
```
前端运行在 `http://localhost:3000` (已配置代理转发 API 请求)。

## 签到流程指南
### 1. 教师端操作 (管理员)
1. 使用管理员账号 (`admin`/`admin`) 登录系统。
2. 进入 **教师仪表盘**，在 "创建新课程" 区域输入课程名称和时长。
3. 点击 "创建课程" 后，课程将显示在 "我的课程" 列表中。
4. 点击课程卡片上的 "查看详情"，系统将弹出包含 **二维码** 和 **8位签到码** 的大屏幕页面。
5. 将此页面投影给学生扫描或查看。

### 2. 学生端操作
1. 使用学生账号 (`student`/`student`) 或自行注册登录。
2. 进入 **学生仪表盘**，主要有两种签到方式：
   - **方式一 (推荐)**: 点击 "扫描二维码" 按钮，授权摄像头权限后扫描教师展示的二维码。
   - **方式二**: 在 "快速签到" 输入框中手动输入 8 位签到码，点击 "提交签到"。
3. 签到成功后，系统会提示成功信息，并在下方的 "签到记录" 中更新状态。

## 默认账号
- **管理员 (教师)**: `admin` / `admin`
- **学生**: `student` / `student`
- 或者通过页面上的注册功能自行注册。

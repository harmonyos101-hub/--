# Mood Companion Backend

基于 **Java + Spring Boot + MySQL** 的情绪陪伴与情绪数据分析后端。支持情绪打卡、AI 树洞陪伴、情绪数据分析、减压工具箱与风险提醒机制。

## 功能概览
- 😊 **情绪打卡系统**：每日情绪选择、文字日记、原因标签（学习/人际/恋爱/就业等）。
- 💬 **AI 情绪树洞**：情绪识别、共情式回应、轻度建议。
- 📈 **情绪数据分析中心**：趋势折线图、比例统计、词云、压力来源统计、压力热力图。
- 🌿 **减压工具箱**：音乐/呼吸训练/冥想/烦恼拆解。
- 🚨 **风险提醒机制**：连续低落与极端词提醒专业资源。

## 运行环境
- Java 17
- MySQL 8.x
- Maven 3.x

## 快速开始
1. 创建数据库
   ```sql
   CREATE DATABASE mood_companion DEFAULT CHARSET utf8mb4;
   ```
2. 配置数据库账号（`src/main/resources/application.yml`）。
3. 一键启动脚本
   ```bash
   ./scripts/start.sh
   ```
   可用环境变量覆盖数据库配置：
   `DB_HOST`、`DB_PORT`、`DB_NAME`、`DB_USER`、`DB_PASSWORD`。
4. 启动服务（手动）
   ```bash
   mvn spring-boot:run
   ```

## 主要接口
### 情绪打卡
- `POST /api/emotions`
- `GET /api/emotions?userId=1`
- `GET /api/emotions/trend?userId=1&start=2024-05-01&end=2024-05-07`
- `GET /api/emotions/ratio?userId=1&start=2024-05-01&end=2024-05-31`
- `GET /api/emotions/wordcloud?userId=1`
- `GET /api/emotions/stress-sources?userId=1`

### AI 情绪树洞
- `POST /api/chat`
- `GET /api/chat/heatmap?userId=1`

### 减压工具箱
- `GET /api/recommendations?emotionType=STRESSED`

### 风险提醒
- `GET /api/risk?userId=1`

## 说明
- AI 情绪识别为轻量级关键词识别，可后续替换为大模型服务。
- 风险提醒为人文关怀提示，并非医学诊断。
- 项目内置 `data.sql` 示例数据，首次启动会自动写入数据库。

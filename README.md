# 黑马点评

黑马点评课程项目的练习版，包含店铺点评、优惠券秒杀和社交互动。`frontend/` 是 Vue 2/Vite 多页前端，`backend/` 是 Spring Boot 后端。Docker Compose 启动 Nginx、后端和独立 Redis，后端连接你配置的 PostgreSQL 数据库。

| 服务 | 默认地址 |
| --- | --- |
| 前端 | http://127.0.0.1:18180/ |
| 后端 | http://127.0.0.1:18181/ |
| PostgreSQL | 通过 `.secrets/postgresql.properties` 配置 |
| Redis | Compose 网络内 `redis:6379`；宿主机回环 `127.0.0.1:16379` |

浏览器的 `/api/` 请求由 Nginx 转发给后端。Redis 有独立持久卷，首次启动时后端会初始化秒杀订单 Stream 的消费组。上传的笔记图片存放在共享卷，Nginx 同时提供前端自带的示例图片。

## 使用指南

数据库配置、首次启动、日常操作和端口设置见 [使用指南](docs/usage/README.md)。

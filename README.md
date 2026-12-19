# 黑马点评

黑马点评课程项目的练习版，包含店铺点评、优惠券秒杀和社交互动。`frontend/` 是 Vue 2/Vite 多页前端，`backend/` 是 Spring Boot 后端。Docker Compose 启动 Nginx、后端和独立 Redis，后端连接你配置的 PostgreSQL 数据库。

| 服务 | 默认地址 |
| --- | --- |
| 前端 | http://127.0.0.1:18180/ |
| 后端 | http://127.0.0.1:18181/ |
| PostgreSQL | 通过 `.secrets/postgresql.properties` 配置 |
| Redis | Compose 网络内 `redis:6379`；宿主机回环 `127.0.0.1:16379` |

浏览器的 `/api/` 请求由 Nginx 转发给后端。Redis 有独立持久卷，首次启动时后端会初始化秒杀订单 Stream 的消费组。上传的笔记图片存放在共享卷，Nginx 同时提供前端自带的示例图片。

## 启动与日常操作

首次启动前，准备一个后端容器可访问的 PostgreSQL 数据库。若使用空库，先执行 [建表脚本](backend/sql/postgresql-schema.sql)，创建表和更新时间触发器。需要店铺、点评等演示数据时，再执行 [样例数据脚本](backend/sql/postgresql-data.sql)。

将 [PostgreSQL 配置示例](.secrets/postgresql.properties.example) 复制为 `.secrets/postgresql.properties`，填写 JDBC URL、用户名和密码，并将文件权限设为 `0600`。该文件由 Git 忽略，后端通过 Compose secret 读取。

```sh
./scripts/up.sh
docker compose ps
```

- 查看后端日志运行 `docker compose logs -f --tail 100 backend`。
- 更新数据库配置后运行 `./scripts/up.sh --force-recreate`，让后端重新加载配置。
- 停止服务运行 `docker compose down`，Redis 数据和上传图片所在的卷会保留。

## 修改宿主机端口

临时修改端口时，在启动命令前设置环境变量。例如，将前端、后端和 Redis 分别映射到 `28180`、`28181` 和 `26379`：

```sh
FRONTEND_PORT=28180 BACKEND_PORT=28181 REDIS_PORT=26379 ./scripts/up.sh
```

如需每次启动都使用相同端口，把需要覆盖的变量写入仓库根目录的 `.env`，然后照常运行 `./scripts/up.sh`。省略的端口沿用上表默认值。

```dotenv
FRONTEND_PORT=28180
BACKEND_PORT=28181
REDIS_PORT=26379
```

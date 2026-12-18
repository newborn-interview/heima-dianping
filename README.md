# 黑马点评

`frontend/` 是 Vue 2/Vite 多页前端，`backend/` 是 Spring Boot 教程完整版。Docker Compose 运行 Nginx、Java 后端和独立 Redis。本机 MySQL 使用项目专属库 `example_db`。

| 服务 | 默认地址 |
| --- | --- |
| 前端 | http://127.0.0.1:18180/ |
| 后端 | http://127.0.0.1:18181/ |
| MySQL | 本机 `127.0.0.1:3306`，容器通过 `host.docker.internal:3306` 访问 |
| Redis | Compose 网络内 `redis:6379`；宿主机回环 `127.0.0.1:16379` |

浏览器的 `/api/` 请求由 Nginx 转发给后端。容器里的 Redis 有自己的持久卷，首次启动时后端会初始化秒杀订单 Stream 的消费组。上传的笔记图片存放在共享卷，Nginx 同时提供前端自带的示例图片。

## 首次初始化 MySQL

在本机启动已有的 MySQL。默认读取 `~/Downloads/hm-dianping/config/application.yaml` 的 `spring.datasource.password`。这个文件由 Compose 挂载给后端，保留在 Git 仓库外。其他机器可通过 `MYSQL_CONFIG_FILE` 指定相同结构的 YAML，用户名可在该文件的 `spring.datasource.username` 里设置，默认为 `root`。

只有新库需要执行以下命令。两次提示均输入本机 MySQL 密码。第一条命令在库已存在时会失败，第二条随即跳过。原始 SQL 包含 `DROP TABLE`，请保留这层保护。

```sh
mysql -h 127.0.0.1 -P 3306 -u root -p -e 'CREATE DATABASE `example_db` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci' &&
  mysql -h 127.0.0.1 -P 3306 -u root -p --default-character-set=utf8mb4 example_db < backend/hmdp.sql
```

## 启动与日常操作

```sh
docker compose up -d --build --wait
docker compose ps
curl -fsS http://127.0.0.1:18181/actuator/health
curl -fsS http://127.0.0.1:18180/api/shop-type/list
docker compose exec redis redis-cli ping
docker compose logs -f frontend backend redis
docker compose down
```

后端健康检查通过 Spring Boot Actuator 检查 MySQL 和 Redis。后端应用日志按北京时间显示，带 `+08:00` 偏移。

`docker compose down` 会保留 Redis 和图片卷。前后端宿主机端口可用 `FRONTEND_PORT`、`BACKEND_PORT` 覆盖，Redis 宿主机端口可用 `REDIS_PORT` 覆盖（默认 `16379`，避开其他项目占用的 `6379`）。MySQL 的地址和端口可用 `MYSQL_HOST`、`MYSQL_PORT` 覆盖。Linux 上如果容器无法解析默认的主机名，可以通过 `MYSQL_HOST` 提供容器可访问的宿主机地址。

MySQL 备份走本机已有的方式，也可用 `mysqldump -h 127.0.0.1 -P 3306 -u root -p example_db`，将输出保存到仓库外。回退应用版本时，可在所需的 Git 版本执行同一条 Compose 启动命令，沿用现有库和卷。

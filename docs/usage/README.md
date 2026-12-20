# 黑马点评使用指南

## 首次启动

准备一个后端容器可访问的 PostgreSQL 数据库。若使用空库，先执行 [建表脚本](../../backend/sql/postgresql-schema.sql)，创建表和更新时间触发器。需要店铺、点评等演示数据时，再执行 [样例数据脚本](../../backend/sql/postgresql-data.sql)。

将 [PostgreSQL 配置示例](../../.secrets/postgresql.properties.example) 复制为 `.secrets/postgresql.properties`，填写 JDBC URL、用户名和密码，并将文件权限设为 `0600`。该文件由 Git 忽略，后端通过 Compose secret 读取。

在仓库根目录运行以下命令：

```sh
./scripts/up.sh
docker compose ps
```

## 日常操作

- 查看后端日志运行 `docker compose logs -f --tail 100 backend`。
- 若后端日志出现 `remaining connection slots are reserved`，说明 PostgreSQL 实例的普通连接槽已满。项目后端每个容器最多使用 3 个数据库连接。待实例有空闲连接后，重新运行 `./scripts/up.sh` 启动服务。
- 更新数据库配置后运行 `./scripts/up.sh --force-recreate`，让后端重新加载配置。
- 停止服务运行 `docker compose down`，Redis 数据和上传图片所在的卷会保留。

## 修改宿主机端口

临时修改端口时，在启动命令前设置环境变量。例如，将前端、后端和 Redis 分别映射到 `28180`、`28181` 和 `26379`。

```sh
FRONTEND_PORT=28180 BACKEND_PORT=28181 REDIS_PORT=26379 ./scripts/up.sh
```

如需每次启动都使用相同端口，把需要覆盖的变量写入仓库根目录的 `.env`，然后照常运行 `./scripts/up.sh`。省略的端口沿用 [项目首页列出的默认值](../../README.md)。

```dotenv
FRONTEND_PORT=28180
BACKEND_PORT=28181
REDIS_PORT=26379
```

# 代码使用说明(本项目来自b站[黑马程序员](https://space.bilibili.com/37974444)[redis教程](https://www.bilibili.com/video/BV1cr4y1671t)，仅供参考)

项目代码包含2个分支：
- master : 主分支，包含完整版代码，作为大家的编码参考使用
- init (包含前端资源): 初始化分支，实战篇的初始代码，建议大家以这个分支作为自己开发的基础代码
  - 前端资源位于init分支src/main/resources/nginx-1.18.0下

视频地址:
- [黑马程序员Redis入门到实战教程，深度透析redis底层原理+redis分布式锁+企业解决方案+redis实战](https://www.bilibili.com/video/BV1cr4y1671t)
- [https://www.bilibili.com/video/BV1cr4y1671t](https://www.bilibili.com/video/BV1cr4y1671t)
  - P24起 实战篇

## 本仓库的运行方式

`backend/` 基于上游的 `master` 完整版，已适配 PostgreSQL。请按 [使用指南](../docs/usage/README.md) 启动服务。后端首次连接项目 Redis 时会创建 `stream.orders` 及其消费组 `g1`。

# 黑马点评前端（Vue 2 源码反推版）

由 `heima-dianping-frontend-dist` 发行包（`html/hmdp/` 下的静态页面 + 内联 Vue 实例）反推得到的多页 Vue 2 工程源码。

## 反推说明

发行包是直接可运行的静态多页应用：每个 `.html` 里内联一个 `new Vue({...})`，公共逻辑放在 `js/common.js`，底部导航放在 `js/footer.js`。本仓库将其还原为标准 Vue SFC 工程：

| 发行包 | 源码 |
| --- | --- |
| `*.html` 的 `#app` 模板 + 内联 `<script>` | `src/pages/<page>/App.vue` |
| `js/common.js`（axios 拦截器 + `util`） | `src/api/axios.js` |
| `js/footer.js`（`footBar` 全局组件） | `src/components/FootBar.vue` |
| `css/*.css`（自定义页面样式） | `src/styles/*.css` |
| `css/element.css`、`js/vue.js`、`js/element.js`、`js/axios.min.js` | npm 依赖 `element-ui@2.15.3`、`vue@2.7.16`、`axios@0.18.0` |
| `imgs/`、`favicon.ico` | `public/imgs/`、`public/favicon.ico` |

说明：

- 页面脚本、交互逻辑、文案和原页面里的已知小问题（如 `formatPrice` 的边界判断、`v-model="shop.score/10"` 等）均按原样保留。
- 发行包内置 Vue 2.5.16；源码使用 Vue 2.7.16 以便通过 `@vitejs/plugin-vue2` 编译 SFC，页面 API 行为一致。
- 页面间跳转仍沿用原来的多页方式（`location.href = '/xxx.html?...'`）。
- 页面内联 `<style>` 已移入对应 `App.vue` 的 `<style>` 块。

## 目录结构

```
├── *.html                 # 多页入口：index / login / login2 / shop-list / shop-detail
│                          # blog-detail / blog-edit / info / info-edit / other-info
├── public/
│   ├── favicon.ico
│   └── imgs/              # 静态图片
├── src/
│   ├── api/axios.js       # axios 实例、拦截器、util（getUrlParam、formatPrice）
│   ├── components/FootBar.vue
│   ├── styles/            # main.css 及各页面样式
│   └── pages/<page>/
│       ├── main.js        # 页面入口，引入样式并挂载 App
│       └── App.vue        # 模板 + 原页面脚本逻辑
├── vite.config.js         # 多页 input 配置 + /api 开发代理
├── package.json
└── package-lock.json
```

## 开发与构建

整套应用的启动方式见[仓库根目录 README](../README.md)。容器内的构建通过 mise 使用 Node 22 和仓库的 npm 锁文件。

单独修改前端时，可在本目录运行 `mise exec -- npm ci` 和 `mise exec -- npm run dev`。Vite 开发地址是 `http://localhost:18180/`，需先释放同一端口或传入 `-- --port`。Vite 把 `/api` 转发给 `http://127.0.0.1:18181`，也可以用 `HMDP_DEV_API_URL` 指定后端地址。

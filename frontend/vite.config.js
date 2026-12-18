import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue2'
import { resolve } from 'path'

// 原发行包为多页应用：每个 html 独立挂载一个 Vue 实例
const pages = [
  'index',
  'login',
  'login2',
  'shop-list',
  'shop-detail',
  'blog-detail',
  'blog-edit',
  'info',
  'info-edit',
  'other-info'
]

const input = {}
pages.forEach((page) => {
  input[page] = resolve(__dirname, `${page}.html`)
})

export default defineConfig({
  plugins: [vue()],
  base: '/',
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src')
    }
  },
  server: {
    port: 18180,
    proxy: {
      // 与 nginx 保持一致：/api/xxx -> 后端 /xxx
      '/api': {
        target: process.env.HMDP_DEV_API_URL || 'http://127.0.0.1:18181',
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  },
  build: {
    outDir: 'dist',
    rollupOptions: {
      input
    }
  }
})

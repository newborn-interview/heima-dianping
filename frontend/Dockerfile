FROM ghcr.io/jdx/mise:2026.11.5 AS mise

FROM node:22-bookworm AS build
WORKDIR /app
COPY --from=mise /usr/local/bin/mise /usr/local/bin/mise
COPY .mise.toml package.json package-lock.json ./
RUN mise trust .mise.toml \
    && mise link "node@$(node -p 'process.versions.node')" /usr/local \
    && mise exec -- npm ci --no-audit --no-fund
COPY . .
RUN mise exec -- npm run build

FROM nginx:1.29.8-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/ /usr/share/nginx/html/

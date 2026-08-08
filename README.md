# Bing Daily Wallpaper

一个面向个人欣赏的必应每日壁纸归档站。项目独立位于 `F:\JavaProjects\bing-wallpaper-site`，不依赖或修改其他 Java 工程。

## 设计思路

项目把“壁纸来源、历史数据、展示页面”拆成三个层次：

1. 后端负责调用必应公开接口，解析日期、图片标识、版权信息、缩略图和 4K 外链。
2. MySQL 保存壁纸元数据和外链，不保存大尺寸图片，降低磁盘占用并保留原始来源。
3. Vue 3 页面负责首页视觉展示、月份归档、月度全部图片和详情下载。

历史归档数据来自参考项目公开的月度 Markdown 归档，已经导入 2021-02 至当前月份的数据。后续定时同步继续使用必应接口获取最新壁纸。

## 技术结构

```text
bing-wallpaper-site/
├─ backend/                 Spring Boot REST API
│  ├─ src/main/java/        控制器、同步服务、实体和仓储
│  ├─ src/main/resources/   数据库和同步配置
│  ├─ pom.xml               Java 8 / Spring Boot 2.7
│  └─ Dockerfile
├─ frontend/                Vue 3 + Vue Router CDN 页面
│  ├─ index.html
│  ├─ app.js
│  ├─ styles.css
│  └─ nginx.conf
├─ docker-compose.yml
└─ .env.example
```

## 页面结构

- 首页：今日壁纸、大图主视觉、最近壁纸、月份超链接。
- 历史归档：只列月份，例如 `2026-08`、`2026-07`。
- 月份详情：展示该月份全部壁纸缩略图。
- 图片详情：查看 4K 原图、版权说明、下载链接和 Bing 来源。

首页和归档页面采用浅色纸张背景、细边框、衬线标题、大图视觉和月份列表，整体参考了 [niumoo/bing-wallpaper](https://github.com/niumoo/bing-wallpaper) 的信息组织方式，但前端样式和代码为本项目重新实现。

## 后端接口

| 方法 | 地址 | 作用 |
| --- | --- | --- |
| GET | `/api/wallpapers/today` | 获取今日壁纸 |
| GET | `/api/wallpapers/{date}` | 获取指定日期壁纸 |
| GET | `/api/wallpapers?from=&to=&page=&size=` | 按日期范围分页查询 |
| GET | `/api/wallpapers/months` | 获取有数据的月份列表 |
| GET | `/api/wallpapers/{date}/download?quality=4k` | 跳转到 4K 图片 |
| GET | `/api/wallpapers/{date}/download?quality=thumbnail` | 跳转到缩略图 |
| POST | `/api/wallpapers/sync` | 手动触发最新数据同步 |

## 数据同步

- 启动时执行一次同步。
- 默认每天凌晨 1:15 执行同步。
- 必应接口默认获取最近 8 天，使用日期和图片 ID 保证幂等。
- 历史导入使用 `INSERT IGNORE`，不会覆盖已有日期或产生重复记录。
- 图片 URL 使用必应返回的原生缩略图 URL，4K 使用 UHD URL。

## 本地运行

准备 Java 8、Maven、Docker 和 Docker Compose：

```powershell
cd F:\JavaProjects\bing-wallpaper-site
docker compose up --build
```

默认访问：

- 前端：<http://localhost:8081>
- 后端：<http://localhost:8090>

数据库凭据通过 `.env` 注入，不要把真实密码提交到 Git。可参考 `.env.example`。

## 远程部署

当前虚拟机部署目录为 `/opt/bing-wallpaper-site`：

```bash
cd /opt/bing-wallpaper-site
docker compose up -d
```

由于虚拟机已有服务占用 80 端口，本项目使用：

- 前端 `8081:80`
- 后端 `8090:8080`
- 连接已有 MySQL 的 `bing_wallpaper` 数据库

## 安全与运维注意事项

- 应用使用独立的 `wallpaper_app` 数据库账号，不使用 MySQL root 连接应用。
- 不删除 MySQL 数据卷，不将原始壁纸下载到本地。
- 生产环境建议给 Nginx 日志配置轮转，避免 Docker JSON 日志占满系统盘。
- 如果需要公开访问，建议通过现有 Nginx 反向代理到 `8081`，并增加 HTTPS。

## 许可证与来源

本项目为独立实现。壁纸图片来自 Bing，仅用于个人欣赏；展示页面保留图片来源和版权信息。参考项目采用 Apache-2.0，详情见其 [LICENSE](https://github.com/niumoo/bing-wallpaper/blob/main/LICENSE.md)。

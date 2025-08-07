# Spring Cloud Gateway 项目

## 构建镜像

在项目根目录下执行：

```sh
docker build -t spring-cloud-gateway .
```

## 运行容器

### 1. 仅运行服务
```sh
docker run -p 10010:10010 spring-cloud-gateway
```

### 2. 挂载本地 config-repo 目录（可选）
如需在容器内使用本地 config-repo 作为兜底配置，可加挂载参数：

```sh
docker run -p 10010:10010 -v $(pwd)/config-repo:/app/config-repo spring-cloud-gateway
```
Windows 下可用：
```sh
docker run -p 10010:10010 -v %cd%/config-repo:/app/config-repo spring-cloud-gateway
```

## 说明
- 镜像基于 eclipse-temurin:17-jre-ubi9-minimal。
- 默认暴露端口 10010。
- 支持远程 Git 仓库和本地 config-repo 兜底配置。
- 可通过访问 `/actuator/refresh` 实现配置热更新。


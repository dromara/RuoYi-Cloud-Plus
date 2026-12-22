此服务为 Spring Cloud Gateway 的 Servlet MVC 版本。

Gateway MVC WebSocket 代理已启用。WebSocket 握手会沿用匹配的 HTTP 路由，并转发到对应服务。资源服务消息端点可通过 `/resource/message` 访问，路由去掉 `/resource` 前缀后转发到 `/message`。允许的 WebSocket 来源在 Nacos 的 `ruoyi-gateway.yml` 中通过 `spring.cloud.gateway.server.webmvc.websocket.allowed-origins` 配置。

建议在 JDK 21 启动虚拟线程的基础上使用。在 JDK 17 下使用，性能比原版差很多。


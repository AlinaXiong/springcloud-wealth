# Spring Cloud 财富管理项目

这是一个可直接启动的 Spring Cloud 财富管理示例项目，默认支持 `standalone` 本地运行模式，同时保留 `cloud` 模式用于接入完整基础设施。

## 技术栈

- Java 21
- Spring Boot 4.0.5
- Spring Cloud 2025.1.1
- Spring Cloud Alibaba 2025.1.0.0
- Spring Cloud Gateway
- OpenFeign
- Spring Cloud LoadBalancer
- Resilience4j Circuit Breaker
- Nacos Discovery / Nacos Config
- Spring Security + JWT + OAuth2 Resource Server
- Spring Data JPA
- H2 / MySQL
- Redis Cache
- Spring Cloud Stream + Kafka Binder
- Spring Boot Actuator
- Micrometer Tracing + Zipkin

## 项目结构

- `wealth-gateway`: API 网关，统一鉴权和路由入口
- `wealth-auth-service`: 登录认证服务，签发 JWT
- `wealth-customer-service`: 客户中心
- `wealth-product-service`: 产品中心，带缓存
- `wealth-portfolio-service`: 投资组合中心，聚合客户和产品信息，支持申购，并发布 Kafka 交易事件
- `wealth-notification-service`: 通知中心，消费 Kafka 交易事件
- `wealth-common`: 通用 DTO、统一返回、JWT 工具和异常处理
- `deploy/docker-compose.yml`: Nacos、MySQL、Redis、Kafka、Zipkin 编排
- `scripts/start-standalone.ps1`: Windows 一键启动本地版

## 默认运行方式

### 1. 本地独立运行

项目默认就是本地模式。基础查询接口不依赖 Docker；如果要体验 Kafka 交易事件，请先启动 Kafka：

```powershell
cd E:\Code\springcloud-wealth\deploy
docker compose up -d kafka
```

然后启动服务：

```powershell
cd E:\Code\springcloud-wealth
.\mvnw.cmd clean package -DskipTests
.\scripts\start-standalone.ps1
```

启动端口：

- Gateway: `8080`
- Auth: `8081`
- Customer: `8082`
- Product: `8083`
- Portfolio: `8084`
- Notification: `8085`

### 2. 云化基础设施模式

先启动基础设施：

```powershell
cd E:\Code\springcloud-wealth\deploy
docker compose up -d
```

再分别用 `cloud` profile 启动每个服务：

```powershell
cd E:\Code\springcloud-wealth
.\mvnw.cmd -pl wealth-auth-service spring-boot:run "-Dspring-boot.run.profiles=cloud"
```

其余服务同理。

## 登录账号

- `admin / admin123`
- `alice / alice123`
- `bob / bob123`

## 快速体验

### 1. 获取 Token

```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "alice",
  "password": "alice123"
}
```

### 2. 查询客户

```http
GET http://localhost:8080/api/customers
Authorization: Bearer <token>
```

### 3. 查询产品

```http
GET http://localhost:8080/api/products
Authorization: Bearer <token>
```

### 4. 查询投资组合

```http
GET http://localhost:8080/api/portfolios/1
Authorization: Bearer <token>
```

### 5. 发起申购

```http
POST http://localhost:8080/api/portfolios/purchase
Authorization: Bearer <token>
Content-Type: application/json

{
  "customerId": 1,
  "productId": 2,
  "amount": 10000
}
```

申购成功后，`wealth-portfolio-service` 会向 Kafka topic `wealth.trade-events` 发布事件，`wealth-notification-service` 会消费并缓存最近事件。

### 6. 查询已消费的交易事件

```http
GET http://localhost:8080/api/notifications/trade-events?customerId=1
Authorization: Bearer <token>
```

## 说明

- 默认 `standalone` 模式下，服务发现使用 `SimpleDiscoveryClient`，因此不用依赖注册中心也能跑通 Gateway、Feign、LoadBalancer。
- 切换到 `cloud` profile 后，会启用 Nacos Discovery / Config、MySQL、Redis 和 Zipkin。
- Kafka 默认地址是 `localhost:9092`，可通过环境变量 `KAFKA_BOOTSTRAP_SERVERS` 修改。

## Interview Lab

`wealth-lab` 是面试快速验证区：不启动 Spring Boot，不连接 Nacos、Kafka、MySQL、Redis 或 Zipkin，适合临时写代码、跑 JUnit、验证业务逻辑。

```powershell
cd E:\Code\springcloud-wealth
cmd /c mvnw.cmd -pl wealth-lab -am test
```

推荐写代码的位置：

- `wealth-lab/src/main/java/com/wealth/lab`
- `wealth-lab/src/test/java/com/wealth/lab`
- 数据初始化采用 `CommandLineRunner` 自动注入演示数据，方便直接联调。

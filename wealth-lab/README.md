# Wealth Lab

`wealth-lab` 是面试和日常验证专用模块，不启动 Spring Boot，不连接 Nacos、Kafka、MySQL、Redis 或 Zipkin。

## 适合放什么

- 临时业务规则验证
- 算法题和集合/并发/Stream 练习
- 财富管理领域的小模型、小计算器
- 可快速运行的 JUnit 测试

## 推荐运行方式

只跑这个模块：

```powershell
cd E:\Code\springcloud-wealth
cmd /c mvnw.cmd -pl wealth-lab test
```

默认不依赖任何业务模块，所以也可以直接运行 `cmd /c mvnw.cmd -pl wealth-lab test`。

## 写代码的位置

- 正式验证代码：`src/main/java/com/wealth/lab`
- 快速测试代码：`src/test/java/com/wealth/lab`

面试现场建议优先写测试，让输入、输出、边界条件都清楚。

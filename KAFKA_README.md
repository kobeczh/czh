# Kafka 配置使用说明

本项目包含完整的Kafka配置，支持生产者、消费者和Kafka Streams功能。

## 配置说明

### 1. 配置文件 (application.yml)

```yaml
spring:
  kafka:
    bootstrap-servers: your.host.name:9092
    consumer:
      group-id: my-group
      auto-offset-reset: earliest
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.apache.kafka.common.serialization.StringDeserializer
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.apache.kafka.common.serialization.StringSerializer
    topic:
      name: my-topic
```

### 2. 主要组件

#### KafkaConfig 配置类
- **位置**: `src/main/java/com/example/shirodemo/config/kafkaConfig.java`
- **功能**: 
  - 生产者配置（可靠性、重试、批量等）
  - 消费者配置（自动提交、会话超时等）
  - Kafka Streams配置（精确一次处理保证）
  - 各种Bean的创建（ProducerFactory、ConsumerFactory等）

#### KafkaProducerService 生产者服务
- **位置**: `src/main/java/com/example/shirodemo/service/KafkaProducerService.java`
- **功能**:
  - 发送简单消息
  - 发送带key的消息
  - 异步发送消息
  - 发送到指定主题

#### KafkaConsumerService 消费者服务
- **位置**: `src/main/java/com/example/shirodemo/service/KafkaConsumerService.java`
- **功能**:
  - 单个消息监听
  - 批量消息监听
  - 手动确认消息处理
  - 消息业务逻辑处理

#### KafkaStreamsService 流处理服务
- **位置**: `src/main/java/com/example/shirodemo/service/KafkaStreamsService.java`
- **功能**:
  - 消息过滤和转换
  - 消息长度统计
  - 按key分组统计
  - 重要消息检测

#### KafkaController REST API控制器
- **位置**: `src/main/java/com/example/shirodemo/controller/KafkaController.java`
- **功能**: 提供HTTP接口来发送消息

## 使用方法

### 1. 启动应用

确保Kafka服务器正在运行，然后启动Spring Boot应用：

```bash
mvn spring-boot:run
```

### 2. 发送消息

#### 发送简单消息
```bash
curl -X POST http://localhost:8080/api/kafka/send \
  -H "Content-Type: text/plain" \
  -d "Hello Kafka!"
```

#### 发送带key的消息
```bash
curl -X POST http://localhost:8080/api/kafka/send-with-key \
  -H "Content-Type: application/json" \
  -d '{"key": "user123", "message": "Hello from user123"}'
```

#### 异步发送消息
```bash
curl -X POST http://localhost:8080/api/kafka/send-async \
  -H "Content-Type: application/json" \
  -d '{"key": "async-key", "message": "异步消息"}'
```

#### 发送到指定主题
```bash
curl -X POST http://localhost:8080/api/kafka/send-to-topic/custom-topic \
  -H "Content-Type: application/json" \
  -d '{"key": "custom-key", "message": "发送到自定义主题"}'
```

### 3. 健康检查

```bash
curl http://localhost:8080/api/kafka/health
```

## 功能特性

### 生产者特性
- ✅ 消息可靠性保证（acks=all）
- ✅ 自动重试机制（retries=3）
- ✅ 批量发送优化
- ✅ 异步发送支持
- ✅ 自定义主题支持

### 消费者特性
- ✅ 自动偏移量提交
- ✅ 批量消息处理
- ✅ 手动确认机制
- ✅ 并发消费者支持
- ✅ 错误处理和重试

### Kafka Streams特性
- ✅ 实时消息处理
- ✅ 消息过滤和转换
- ✅ 统计和聚合
- ✅ 精确一次处理保证
- ✅ 状态存储支持

## 配置参数说明

### 生产者配置
- `acks=all`: 确保所有副本都收到消息
- `retries=3`: 发送失败时重试3次
- `batch.size=16384`: 批量发送大小16KB
- `linger.ms=1`: 等待时间1毫秒
- `buffer.memory=33554432`: 缓冲区大小32MB

### 消费者配置
- `enable.auto.commit=true`: 启用自动提交
- `auto.commit.interval.ms=1000`: 自动提交间隔1秒
- `session.timeout.ms=30000`: 会话超时30秒
- `heartbeat.interval.ms=3000`: 心跳间隔3秒

### Kafka Streams配置
- `processing.guarantee=exactly_once_v2`: 精确一次处理保证
- `state.dir=/tmp/kafka-streams`: 状态存储目录

## 注意事项

1. **Kafka服务器**: 确保Kafka服务器正在运行且可访问
2. **主题创建**: 确保主题已存在，或配置自动创建
3. **权限**: 确保应用有足够的权限读写主题
4. **网络**: 确保网络连接正常
5. **资源**: 监控内存和CPU使用情况

## 故障排除

### 常见问题

1. **连接失败**: 检查bootstrap-servers配置
2. **主题不存在**: 手动创建主题或配置自动创建
3. **权限不足**: 检查Kafka ACL配置
4. **内存不足**: 调整JVM参数和Kafka配置

### 日志查看

应用启动后，可以在日志中看到：
- Kafka连接状态
- 消费者组信息
- 消息处理情况
- Streams处理结果

## 扩展建议

1. **监控**: 集成Micrometer进行指标监控
2. **安全**: 配置SASL/SSL认证
3. **性能**: 根据负载调整并发数和批量大小
4. **容错**: 添加更多的错误处理和重试逻辑

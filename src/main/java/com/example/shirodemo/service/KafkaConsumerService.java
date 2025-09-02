package com.example.shirodemo.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    /**
     * 监听单个消息
     * @param message 消息内容
     * @param topic 主题名称
     * @param partition 分区号
     * @param offset 偏移量
     */
    @KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void listenSingleMessage(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        
        logger.info("收到消息 - Topic: {}, Partition: {}, Offset: {}, Message: {}", 
                   topic, partition, offset, message);
        
        // 在这里处理消息逻辑
        processMessage(message);
    }

    /**
     * 批量监听消息
     * @param messages 消息列表
     */
    @KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}-batch")
    public void listenBatchMessages(List<ConsumerRecord<String, String>> messages) {
        logger.info("收到批量消息，数量: {}", messages.size());
        
        for (ConsumerRecord<String, String> record : messages) {
            logger.info("批量消息 - Topic: {}, Partition: {}, Offset: {}, Key: {}, Value: {}", 
                       record.topic(), record.partition(), record.offset(), 
                       record.key(), record.value());
            
            // 处理每条消息
            processMessage(record.value());
        }
    }

    /**
     * 手动确认的消息监听器
     * @param message 消息内容
     * @param acknowledgment 确认对象
     */
    @KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}-manual")
    public void listenWithManualAck(@Payload String message, Acknowledgment acknowledgment) {
        logger.info("收到需要手动确认的消息: {}", message);
        
        try {
            // 处理消息
            processMessage(message);
            
            // 手动确认消息
            acknowledgment.acknowledge();
            logger.info("消息处理成功，已确认");
            
        } catch (Exception e) {
            logger.error("消息处理失败: {}", e.getMessage(), e);
            // 不确认消息，让Kafka重新投递
        }
    }

    /**
     * 处理消息的业务逻辑
     * @param message 消息内容
     */
    private void processMessage(String message) {
        // 在这里实现具体的业务逻辑
        logger.info("正在处理消息: {}", message);
        
        // 示例：简单的消息处理逻辑
        if (message.contains("error")) {
            logger.warn("检测到错误消息: {}", message);
        } else if (message.contains("important")) {
            logger.info("处理重要消息: {}", message);
        } else {
            logger.debug("处理普通消息: {}", message);
        }
        
        // 模拟处理时间
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

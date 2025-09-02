package com.example.shirodemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.util.concurrent.*;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private com.example.shirodemo.config.kafkaConfig kafkaConfig;

    /**
     * 发送消息到Kafka主题
     * @param message 消息内容
     */
    public void sendMessage(String message) {
        String topic = kafkaConfig.getTopicName();
        kafkaTemplate.send(topic, message);
    }

    /**
     * 发送带key的消息
     * @param key 消息key
     * @param message 消息内容
     */
    public void sendMessage(String key, String message) {
        String topic = kafkaConfig.getTopicName();
        kafkaTemplate.send(topic, key, message);
    }

    /**
     * 异步发送消息并处理结果
     * @param key 消息key
     * @param message 消息内容
     * @return CompletableFuture<SendResult<String, String>>
     */
    public CompletableFuture<SendResult<String, String>> sendMessageAsync(String key, String message) {
        String topic = kafkaConfig.getTopicName();
        return  kafkaTemplate.send(topic, key, message);
    }

    /**
     * 发送消息到指定主题
     * @param topic 主题名称
     * @param key 消息key
     * @param message 消息内容
     */
    public void sendMessageToTopic(String topic, String key, String message) {
        kafkaTemplate.send(topic, key, message);
    }
}

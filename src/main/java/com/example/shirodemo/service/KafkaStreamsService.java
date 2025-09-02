package com.example.shirodemo.service;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.KTable;
import org.apache.kafka.streams.kstream.Printed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class KafkaStreamsService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaStreamsService.class);

    @Value("${spring.kafka.topic.name}")
    private String inputTopic;

    private final StreamsBuilder streamsBuilder;

    public KafkaStreamsService(StreamsBuilder streamsBuilder) {
        this.streamsBuilder = streamsBuilder;
    }

    @PostConstruct
    public void buildPipeline() {
        // 创建输入流
        KStream<String, String> inputStream = streamsBuilder.stream(inputTopic);

        // 示例1：简单的消息转换和过滤
        KStream<String, String> processedStream = inputStream
            .filter((key, value) -> value != null && !value.isEmpty())
            .mapValues(value -> "处理后的消息: " + value.toUpperCase())
            .peek((key, value) -> logger.info("处理消息 - Key: {}, Value: {}", key, value));

        // 示例2：统计消息长度
        KStream<String, String> lengthStream = inputStream
            .mapValues(value -> "消息长度: " + (value != null ? value.length() : 0))
            .peek((key, value) -> logger.info("长度统计 - Key: {}, Value: {}", key, value));

        // 示例3：按key分组统计
        KTable<String, Long> countTable = inputStream
            .groupByKey()
            .count();
        // 示例4：检测包含特定关键词的消息
        KStream<String, String> importantStream = inputStream
            .filter((key, value) -> value != null && 
                    (value.contains("important") || value.contains("error") || value.contains("urgent")))
            .mapValues(value -> "重要消息: " + value)
            .peek((key, value) -> logger.warn("检测到重要消息 - Key: {}, Value: {}", key, value));

        // 打印流到控制台（仅用于调试）
        processedStream.print(Printed.toSysOut());
        lengthStream.print(Printed.toSysOut());
        importantStream.print(Printed.toSysOut());

        logger.info("Kafka Streams 管道构建完成");
    }

    /**
     * 获取输入主题名称
     */
    public String getInputTopic() {
        return inputTopic;
    }
}

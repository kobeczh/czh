package com.example.shirodemo.controller;

import com.example.shirodemo.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    /**
     * 发送简单消息
     * @param message 消息内容
     * @return 响应结果
     */
    @PostMapping("/send")
    public ResponseEntity<Map<String, Object>> sendMessage(@RequestBody String message) {
        try {
            kafkaProducerService.sendMessage(message);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "消息发送成功");
            response.put("data", message);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "消息发送失败: " + e.getMessage());
            
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * 发送带key的消息
     * @param request 包含key和message的请求体
     * @return 响应结果
     */
    @PostMapping("/send-with-key")
    public ResponseEntity<Map<String, Object>> sendMessageWithKey(@RequestBody Map<String, String> request) {
        try {
            String key = request.get("key");
            String message = request.get("message");
            
            if (key == null || message == null) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "key和message不能为空");
                return ResponseEntity.badRequest().body(response);
            }
            
            kafkaProducerService.sendMessage(key, message);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "消息发送成功");
            response.put("data", Map.of("key", key, "message", message));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "消息发送失败: " + e.getMessage());
            
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * 异步发送消息
     * @param request 包含key和message的请求体
     * @return 响应结果
     */
    @PostMapping("/send-async")
    public ResponseEntity<Map<String, Object>> sendMessageAsync(@RequestBody Map<String, String> request) {
        try {
            String key = request.get("key");
            String message = request.get("message");
            
            if (key == null || message == null) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "key和message不能为空");
                return ResponseEntity.badRequest().body(response);
            }
            
            CompletableFuture<org.springframework.kafka.support.SendResult<String, String>> future = 
                kafkaProducerService.sendMessageAsync(key, message);
            
            // 异步处理结果
            future.whenComplete((result, throwable) -> {
                if (throwable != null) {
                    System.err.println("异步发送失败: " + throwable.getMessage());
                } else {
                    System.out.println("异步发送成功: " + result.getProducerRecord().value());
                }
            });
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "异步消息发送请求已提交");
            response.put("data", Map.of("key", key, "message", message));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "异步消息发送失败: " + e.getMessage());
            
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * 发送消息到指定主题
     * @param topic 主题名称
     * @param request 包含key和message的请求体
     * @return 响应结果
     */
    @PostMapping("/send-to-topic/{topic}")
    public ResponseEntity<Map<String, Object>> sendMessageToTopic(
            @PathVariable String topic,
            @RequestBody Map<String, String> request) {
        try {
            String key = request.get("key");
            String message = request.get("message");
            
            if (key == null || message == null) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "key和message不能为空");
                return ResponseEntity.badRequest().body(response);
            }
            
            kafkaProducerService.sendMessageToTopic(topic, key, message);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "消息发送成功");
            response.put("data", Map.of("topic", topic, "key", key, "message", message));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "消息发送失败: " + e.getMessage());
            
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * 健康检查接口
     * @return 响应结果
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Kafka Service");
        response.put("timestamp", System.currentTimeMillis());
        
        return ResponseEntity.ok(response);
    }
}

package com.example.shirodemo.controller;


import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/stock")
public class stockRedissonController {
    @Autowired
    private RedissonClient redissonClient;

    @GetMapping("/test")
    public void stockTest(){
        RLock lock = redissonClient.getLock("stock_lock");
        lock.lock();
        try {
            System.out.println("加锁成功");
        } finally {
            lock.unlock();
        }

    }
}

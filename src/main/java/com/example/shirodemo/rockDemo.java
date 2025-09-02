package com.example.shirodemo;

import com.example.shirodemo.handle.RejectedHandler;
import org.junit.Test;
import org.springframework.validation.ObjectError;

import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class rockDemo {

    static ArrayList<Thread> list=new ArrayList<>();
    static Object lock=new Object();

    public static void main(String[] args) throws InterruptedException {

        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(()->{
                synchronized (lock){
                    try {
                        System.out.println("线程"+Thread.currentThread().getName()+"等待");
                        TimeUnit.MILLISECONDS.sleep(200);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            },"线程"+i);

            list.add(thread);
        }

        System.out.println("等待所有线程");

        synchronized (lock){
            for (Thread thread : list) {
                System.out.println("线程"+thread.getName());
                thread.start();


                TimeUnit.MILLISECONDS.sleep(1);

            }
        }







  /*      ReentrantLock reentrantLock = new ReentrantLock();
        Condition condition = reentrantLock.newCondition();

        try{
            reentrantLock.lock();
            System.out.println("线程1等待");
            condition.await(1, TimeUnit.SECONDS);
        }catch (InterruptedException e){
            e.printStackTrace();
        }finally {
            if (reentrantLock.isHeldByCurrentThread()) {
                reentrantLock.unlock();
            }
        }

        System.out.println("hello world");*/
    }

    //定义一个拒绝策略
    private RejectedHandler rejectedHandler;

    @Test
    public void threadDemo(){
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 10, 10, TimeUnit.SECONDS, new ArrayBlockingQueue<>(10));
        threadPoolExecutor.setRejectedExecutionHandler(rejectedHandler);


        for (int i = 0; i < 10; i++) {
            threadPoolExecutor.execute(()->{
                System.out.println("线程"+Thread.currentThread().getName()+"执行");
            });
        }

    }



}

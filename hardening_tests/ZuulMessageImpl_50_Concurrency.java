package com.netflix.zuul.message;

import com.netflix.zuul.context.SessionContext;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.buffer.Unpooled;

public class ZuulMessageImpl_50_Concurrency {
    public static void main(String[] args) throws InterruptedException {
        ZuulMessageImpl message = new ZuulMessageImpl(new SessionContext());
        int threads = 10;
        int iterations = 1000;
        ExecutorService executor = Executors.newFixedThreadPool(threads);

        System.out.println("Running concurrent bufferBodyContents...");
        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                for (int j = 0; j < iterations; j++) {
                    message.bufferBodyContents(new DefaultHttpContent(Unpooled.buffer(0)));
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        int expected = threads * iterations;
        int actual = message.getBodyContents() instanceof List ? ((List)message.getBodyContents()).size() : -1;

        System.out.println("Expected size: " + expected);
        System.out.println("Actual size: " + actual);

        if (actual != expected) {
            System.out.println("Vulnerability confirmed: Race condition in bufferBodyContents leads to data loss.");
        }
    }
}

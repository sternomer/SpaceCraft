package com.spaceCraft.spaceCraft.dispatch;

import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class ThreadPoolDispatchEngine implements DispatchEngine {

    private final ExecutorService executor;

    public ThreadPoolDispatchEngine() {
        this.executor = Executors.newFixedThreadPool(4);
    }

    @Override
    public void submit(DispatchJob job) {
        executor.submit(job);
    }

    @Override
    public void shutdown() {
        executor.shutdown();
    }
}

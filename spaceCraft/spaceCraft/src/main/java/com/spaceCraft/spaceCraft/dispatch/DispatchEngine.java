package com.spaceCraft.spaceCraft.dispatch;

public interface DispatchEngine {

    void submit(DispatchJob job);

    void shutdown();
}

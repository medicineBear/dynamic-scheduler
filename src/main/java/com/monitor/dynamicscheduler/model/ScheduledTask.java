package com.monitor.dynamicscheduler.model;

import java.util.Map;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 14:48
 */
public interface ScheduledTask {
    String getTaskId();

    long getFixedDelayMillis();

    Map<String, Object> getParameters();

    void execute() throws Exception;

    default void onFailure(Throwable cause) {
        System.err.println("Task " + getTaskId() + " failed: " + cause.getMessage());
    }
}


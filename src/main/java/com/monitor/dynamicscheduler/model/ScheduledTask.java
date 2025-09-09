package com.monitor.dynamicscheduler.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 14:48
 */
public interface ScheduledTask {
    /**
     * task的标识
     * @return taskId
     */
    String getTaskId();

    /**
     * task的间隔时间
     * @return taskFixedDelayMills
     */
    long getFixedDelayMillis();

    /**
     * task对应的参数
     * @return 参数
     */
    Map<String, Object> getParameters();

    /**
     * task 执行
     * @throws Exception 丢出的异常
     */
    void execute() throws Exception;


    /**
     * 获取 Logger Obj
     *
     * @return Logger进程
     */
    default Logger getLogger() {
        return LoggerFactory.getLogger(getClass());
    }

    /**
     * task异常的处理
     *
     * @param cause task失败的error
     */
    default void onFailure(Throwable cause) {
        getLogger().error("Task {} failed with parameters: {}",
                getTaskId(), getParameters(), cause);
    }

}


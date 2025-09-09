package com.monitor.dynamicscheduler.task;

import com.monitor.dynamicscheduler.model.ScheduledTask;
import com.monitor.dynamicscheduler.model.TaskDefinition;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 14:46
 */
@Component
public class TaskFactory {
    private final Map<String, Function<TaskDefinition, ScheduledTask>> creators = new ConcurrentHashMap<>();

    /**
     * task类型的创建
     * @param taskType task类型
     * @param creator task的构建函数
     */
    public void registerCreator(String taskType, Function<TaskDefinition, ScheduledTask> creator) {
        creators.put(taskType, creator);
    }

    /**
     * Task的创建
     * @param taskType task的类型
     * @param definition task的参数
     * @return task
     */
    public ScheduledTask createTask(String taskType, TaskDefinition definition) {
        Function<TaskDefinition, ScheduledTask> creator = creators.get(taskType);
        if (creator == null) {
            throw new IllegalArgumentException("Unknown task type: " + taskType);
        }
        return creator.apply(definition);
    }
}



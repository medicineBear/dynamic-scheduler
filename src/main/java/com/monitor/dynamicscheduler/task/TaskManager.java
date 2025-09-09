package com.monitor.dynamicscheduler.task;

import com.monitor.dynamicscheduler.model.ScheduledTask;
import com.monitor.dynamicscheduler.model.TaskDefinition;
import org.springframework.stereotype.Component;

import java.util.function.Function;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 14:46
 */
@Component
public class TaskManager {
    private final TaskRunner runner;
    private final TaskFactory factory;

    public TaskManager(TaskRunner runner, TaskFactory factory) {
        this.runner = runner;
        this.factory = factory;
    }

    public void registerTaskType(String taskType,
                                 Function<TaskDefinition, ScheduledTask> creator) {
        factory.registerCreator(taskType, creator);
    }

    public void scheduleTask(String taskType, TaskDefinition definition) {
        ScheduledTask task = factory.createTask(taskType, definition);
        runner.scheduleTask(task);
    }

    public void cancelTask(String taskId) {
        runner.cancelTask(taskId);
    }
}


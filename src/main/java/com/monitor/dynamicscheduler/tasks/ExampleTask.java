package com.monitor.dynamicscheduler.tasks;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 15:06
 */

import com.monitor.dynamicscheduler.model.ScheduledTask;
import com.monitor.dynamicscheduler.model.TaskDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class ExampleTask implements ScheduledTask {
    private static final Logger logger = LoggerFactory.getLogger(ExampleTask.class);
    private final TaskDefinition definition;

    public ExampleTask(TaskDefinition definition) {
        this.definition = definition;
    }

    @Override
    public String getTaskId() {
        return definition.taskId();
    }

    @Override
    public long getFixedDelayMillis() {
        return definition.fixedDelay();
    }

    @Override
    public Map<String, Object> getParameters() {
        return definition.params();
    }

    @Override
    public void execute() throws Exception {
        // 模拟任务处理
        Map<String, Object> params = getParameters();
        if ("fail".equals(params.get("mode"))) {
            throw new RuntimeException("Simulated task failure");
        }
        logger.info("{}", params);
        logger.info("executing task {}", definition.taskId());
    }

    @Override
    public void onFailure(Throwable cause) {
        logger.error("Task {} failed with parameters: {}",
                getTaskId(), getParameters(), cause);
    }
}

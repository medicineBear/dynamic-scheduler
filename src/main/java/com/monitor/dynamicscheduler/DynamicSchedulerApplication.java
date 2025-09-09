package com.monitor.dynamicscheduler;

import com.monitor.dynamicscheduler.config.TaskConfigProperties;
import com.monitor.dynamicscheduler.model.TaskDefinition;
import com.monitor.dynamicscheduler.task.TaskManager;
import com.monitor.dynamicscheduler.tasks.ExampleTask;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;


/**
 * 定时器Task Monitor
 *
 * @author Yao.mou
 */
@SpringBootApplication
public class DynamicSchedulerApplication implements ApplicationRunner {

    private final TaskManager taskManager;
    private final TaskConfigProperties configProperties;

    public DynamicSchedulerApplication(TaskManager taskManager,TaskConfigProperties configProperties) {
        this.taskManager = taskManager;
        this.configProperties = configProperties;
    }

    public static void main(String[] args) {
        SpringApplication.run(DynamicSchedulerApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 1. 注册任务类型
        taskManager.registerTaskType("example", ExampleTask::new);

        // 2. 从配置文件加载任务
        configProperties.getGroups().forEach((groupName, group) -> {
            Map<String, Object> commonParas = group.getCommonParas();
            group.getInstances().forEach(instance -> {
                if (instance.isEnabled()) {
                    taskManager.scheduleTask(groupName,
                            new TaskDefinition(
                                    group.getBaseTaskId() + "-" + instance.hashCode(),
                                    group.getFixedDelay(),
                                  instance.getMergedParams(commonParas)
                            )
                    );
                }
            });
        });
    }
}

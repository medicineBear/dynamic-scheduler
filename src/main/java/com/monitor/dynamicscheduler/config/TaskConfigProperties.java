package com.monitor.dynamicscheduler.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 13:21
 */
@Data
@Component
@ConfigurationProperties(prefix = "task")
public class TaskConfigProperties {
     private Map<String, TaskGroup> groups = new HashMap<>();

    @Data
    public static class TaskGroup {
        private String baseTaskId;
        private long fixedDelay;
        private Map<String, Object> commonParas = new HashMap<>();
        private List<TaskInstance> instances;
    }

    @Data
    public static class TaskInstance {
        private String id;
        private Map<String, Object> params;
        private boolean enabled = true;

        public Map<String,Object> getMergedParams(Map<String,Object> commonParams){
            Map<String,Object> mergedParams = new HashMap<>(commonParams);
            if (this.params != null) {
                mergedParams.putAll(params);
            }
            return mergedParams;
        }
    }
}
package com.monitor.dynamicscheduler.model;

import java.util.Map;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 14:24
 */
public record TaskDefinition(String taskId, long fixedDelay, Map<String, Object> params) {

}

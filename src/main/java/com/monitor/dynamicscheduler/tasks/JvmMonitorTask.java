package com.monitor.dynamicscheduler.tasks;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 15:06
 */

import com.monitor.dynamicscheduler.model.ScheduledTask;
import com.monitor.dynamicscheduler.model.TaskDefinition;
import com.monitor.dynamicscheduler.model.jvmTask.MBeanInfo;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JvmMonitorTask implements ScheduledTask {
    private static final Logger logger = LoggerFactory.getLogger(JvmMonitorTask.class);
    private final TaskDefinition definition;
    private final List<MBeanInfo> mBeanInfos = new ArrayList<>();

    public JvmMonitorTask(TaskDefinition definition) {
        this.definition = definition;
        convertMbeanInfo((Map<String, Object>) definition.params().get("mbeans"));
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
        logger.info("executing task {}", definition.taskId());
        logger.info("mbeans {}", this.mBeanInfos);
    }

    @Override
    public void onFailure(Throwable cause) {
        logger.error("Task {} failed with parameters: {}",
                getTaskId(), getParameters(), cause);
    }

    private void convertMbeanInfo(Map<String, Object> mbeanInfo) {

        for (Map.Entry<String, Object> entry : mbeanInfo.entrySet()) {
            if (entry.getValue() instanceof Map) {
                @SuppressWarnings("unchecked")
                val value = (Map<String, Object>) entry.getValue();
                MBeanInfo mBeanInfo = new MBeanInfo();
                mBeanInfo.setObjectName(value.getOrDefault("objectName", "").toString());
                mBeanInfo.setCompositeName(value.getOrDefault("compositeName", "").toString());

                if (value.containsKey("attrs")) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> attrs = (Map<String, Object>) value.get("attrs");
                    List<MBeanInfo.AttributeBean> attributes = getAttributeBeans(attrs);
                    mBeanInfo.setAttrs(attributes);
                }
                this.mBeanInfos.add(mBeanInfo);
            }
        }
    }

    private List<MBeanInfo.AttributeBean> getAttributeBeans(Map<String, Object> attrs) {
        List<MBeanInfo.AttributeBean> attributes = new ArrayList<>();
        for (Map.Entry<String, Object> attr : attrs.entrySet()) {
            @SuppressWarnings("unchecked")
            Map<String, String> attrMap = (Map<String, String>) attr.getValue();
            MBeanInfo.AttributeBean attributeBean = new MBeanInfo.AttributeBean();
            attributeBean.setName(attrMap.getOrDefault("name",""));
            attributeBean.setAlias(attrMap.getOrDefault("alias",""));
            attributes.add(attributeBean);
        }
        return attributes;
    }
}

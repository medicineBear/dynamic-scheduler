package com.monitor.dynamicscheduler.model.jvmTask;

import lombok.Data;

import java.util.List;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-09 11:40
 */
@Data
public class MBeanInfo {

    private String objectName;

    private String compositeName;

    private List<AttributeBean> attrs;


    @Data
    public static class AttributeBean {

        private String name;

        private String alias;
    }
}

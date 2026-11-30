package com.javaweb.enums;

import java.util.Map;
import java.util.TreeMap;

public enum EmployeeStatus {
    leftjob(0,"Đã nghỉ việc"),
    work(1,"Đang làm"),
    takeabreak(2,"Tạm nghỉ");
    private Integer code;
    private String value;
    private EmployeeStatus(Integer code, String value) {
        this.code = code;
        this.value = value;
    }
    public Integer getCode() {
        return code;
    }
    public String getValue() {
        return value;
    }
    public static Map<Integer, EmployeeStatus> toMap() {
        Map<Integer, EmployeeStatus> status = new TreeMap<>();
        for (EmployeeStatus employeeStatus : EmployeeStatus.values()) {
            status.put(employeeStatus.getCode(), employeeStatus);
        }
        return status;
    }
    public static EmployeeStatus fromCode(Integer code) {
        if (code != null) {
            for (EmployeeStatus employeeStatus : values()) {
                if(employeeStatus.code.equals(code)) {
                    return employeeStatus;
                }
            }
        }return work;
    }
}

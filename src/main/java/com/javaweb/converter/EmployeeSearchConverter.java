package com.javaweb.converter;

import com.javaweb.builder.EmployeeSearchBuilder;
import com.javaweb.utils.MapUtil;

import java.time.LocalDate;
import java.util.Map;

public class EmployeeSearchConverter {

    public EmployeeSearchBuilder toEmployeeSearchBuilder(Map<String, Object> params) {

        EmployeeSearchBuilder employeeSearchBuilder =
                new EmployeeSearchBuilder.Builder()
                        .setId(MapUtil.getObject(params, "id", Long.class))
                        .setEmployeecode(MapUtil.getObject(params, "employeecode", String.class))
                        .setFullname(MapUtil.getObject(params, "fullname", String.class))
                        .setDataofbirth(MapUtil.getObject(params, "dataofbirth", LocalDate.class))
                        .setGender(MapUtil.getObject(params, "gender", String.class))
                        .setAddress(MapUtil.getObject(params, "address", String.class))
                        .setPhone(MapUtil.getObject(params, "phone", String.class))
                        .setEmail(MapUtil.getObject(params, "email", String.class))
                        .setHiredate(MapUtil.getObject(params, "hiredate", LocalDate.class))
                        .setStatus(MapUtil.getObject(params, "status", Integer.class))
                        .build();

        return employeeSearchBuilder;
    }
}
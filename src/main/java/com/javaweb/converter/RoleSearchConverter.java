package com.javaweb.converter;

import com.javaweb.builder.RoleSearchBuilder;
import com.javaweb.utils.MapUtil;

import java.util.Map;

public class RoleSearchConverter {

    public RoleSearchBuilder toRoleSearchBuilder(
            Map<String, Object> params) {

        RoleSearchBuilder roleSearchBuilder =
                new RoleSearchBuilder.Builder()

                        .setId(MapUtil.getObject(
                                params, "id", Long.class))

                        .setRolename(MapUtil.getObject(
                                params, "rolename", String.class))

                        .setDescription(MapUtil.getObject(
                                params, "description", String.class))

                        .build();

        return roleSearchBuilder;
    }
}
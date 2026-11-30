package com.javaweb.repository.impl;

import com.javaweb.builder.RoleSearchBuilder;
import com.javaweb.repository.custom.RoleRepositoryCustom;
import com.javaweb.repository.entity.RoleEntity;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.lang.reflect.Field;
import java.util.List;

public class RoleRepositoryImpl implements RoleRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    public static void querynomal(RoleSearchBuilder builder, StringBuilder where) {
        try {
            Field[] fields = RoleSearchBuilder.class.getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                Object value = field.get(builder);
                if (value == null) {
                    continue;
                }
                if (field.getType().getName().equals("java.lang.Integer") || field.getType().getName().equals("java.lang.Long")) {
                   where.append(" AND r."+fieldName+" = "+value);
                }
                if (field.getType().getName().equals("java.lang.String")) {
                    where.append(" AND r."+fieldName+" LIKE '%"+value+"%' ");
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public List<RoleEntity> findAll(RoleSearchBuilder roleSearchBuilder) {
        StringBuilder sql = new StringBuilder("SELECT * FROM role r ");
        StringBuilder where = new StringBuilder("WHERE 1=1 ");
        querynomal(roleSearchBuilder, where);
        sql.append(where);
        Query query = entityManager.createNativeQuery(
                sql.toString(),
                RoleEntity.class
        );
        return query.getResultList();
    }
}
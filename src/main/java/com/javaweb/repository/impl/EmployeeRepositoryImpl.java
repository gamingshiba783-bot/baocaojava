package com.javaweb.repository.impl;

import com.javaweb.builder.EmployeeSearchBuilder;
import com.javaweb.repository.custom.EmployeeRepositoryCustom;
import com.javaweb.repository.entity.EmployeeEntity;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.lang.reflect.Field;
import java.util.List;

public class EmployeeRepositoryImpl implements EmployeeRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;
    public static void querynomal(EmployeeSearchBuilder builder, StringBuilder where) {
        try {
            Field[] fields = EmployeeSearchBuilder.class.getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                Object value = field.get(builder);
                if (value == null) {
                    continue;
                }
                if (field.getType().getName().equals("java.lang.Integer") || field.getType().getName().equals("java.lang.Long")) {

                    where.append(" AND e.").append(fieldName)
                            .append(" = ").append(value);
                }
                if (field.getType().getName().equals("java.lang.String")) {
                    where.append(" AND e."+fieldName+" LIKE '%"+value+"%' ");
                }
                if (field.getType().getName().equals("java.time.LocalDate")) {
                    where.append(" AND loan."+fieldName+" = '"+value+"' ");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public List<EmployeeEntity> findAll(EmployeeSearchBuilder employeeSearchBuilder) {
        StringBuilder sql = new StringBuilder("SELECT * FROM employee e ");
        StringBuilder where = new StringBuilder("WHERE 1=1 ");
        querynomal(employeeSearchBuilder, where);
        sql.append(where);
        Query query = entityManager.createNativeQuery(
                sql.toString(), EmployeeEntity.class
        );
        return query.getResultList();
    }
}
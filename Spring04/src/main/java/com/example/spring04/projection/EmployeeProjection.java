package com.example.spring04.projection;

import java.util.List;

import com.example.spring04.entity.Order;

/**
 *  方法名稱 -> Entity
 */
public interface EmployeeProjection {
    Integer getEmployeeid();
    // String getLastName();
    // String getFirstName();
    String getTitle();
    List<Order> getOrders();
}

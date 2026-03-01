package com.ecommerce.service;

import com.ecommerce.entity.OrderItem;

import java.util.List;

public interface ValidateService {
    boolean check(List<String> productIds);
}

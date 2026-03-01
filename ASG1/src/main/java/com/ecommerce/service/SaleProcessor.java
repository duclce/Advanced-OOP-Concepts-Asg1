package com.ecommerce.service;

import com.ecommerce.entity.enums.Category;

public interface SaleProcessor {
    Category category();
    double processSale(double price);
}

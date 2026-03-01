package com.ecommerce.service.impl.saleImpl;

import com.ecommerce.entity.enums.Category;
import com.ecommerce.service.SaleProcessor;

public class FoodSaleProcessor implements SaleProcessor {
    @Override
    public Category category() {
        return Category.FOOD;
    }

    @Override
    public double processSale(double price) {
        return price;
    }
}

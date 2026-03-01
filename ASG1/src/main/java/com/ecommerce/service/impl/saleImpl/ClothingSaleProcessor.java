package com.ecommerce.service.impl.saleImpl;

import com.ecommerce.entity.enums.Category;
import com.ecommerce.service.SaleProcessor;

public class ClothingSaleProcessor implements SaleProcessor {
    @Override
    public Category category() {
        return Category.CLOTHING;
    }

    @Override
    public double processSale(double price) {
        return price * 0.9;
    }
}

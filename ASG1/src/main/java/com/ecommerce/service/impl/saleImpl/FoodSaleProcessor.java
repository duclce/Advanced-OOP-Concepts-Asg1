package com.ecommerce.service.impl.saleImpl;

import com.ecommerce.service.SaleProcessor;

public class FoodSaleProcessor implements SaleProcessor {
    @Override
    public double calculateAfterSaleDiscount(double price) {
        return price;
    }
}

package com.ecommerce.service.impl.saleImpl;

import com.ecommerce.service.SaleProcessor;

public class ElectronicSaleProcessor implements SaleProcessor {
    @Override
    public double calculateAfterSaleDiscount(double price) {
        return price * 0.95;
    }
}

package com.ecommerce.service.impl.saleImpl;

import com.ecommerce.service.SaleService;

public class ElectronicSaleImpl implements SaleService {
    @Override
    public double calculateAfterSaleDiscount(double price) {
        return price * 0.95;
    }
}

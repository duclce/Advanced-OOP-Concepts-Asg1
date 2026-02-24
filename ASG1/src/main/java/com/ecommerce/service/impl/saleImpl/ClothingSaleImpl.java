package com.ecommerce.service.impl.saleImpl;

import com.ecommerce.service.SaleService;

public class ClothingSaleImpl implements SaleService {
    @Override
    public double calculateAfterSaleDiscount(double price) {
        return price * 0.9;
    }
}

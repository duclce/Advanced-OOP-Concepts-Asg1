package com.ecommerce.factory;

import com.ecommerce.service.SaleProcessor;
import com.ecommerce.service.impl.saleImpl.ClothingSaleProcessor;
import com.ecommerce.service.impl.saleImpl.ElectronicSaleProcessor;
import com.ecommerce.service.impl.saleImpl.FoodSaleProcessor;

public class SaleFactory {
    public SaleProcessor getSaleProcessor(String category) {
        switch (category) {
            case "FOOD": return new FoodSaleProcessor();
            case "CLOTHING": return new ClothingSaleProcessor();
            case "ELECTRONICS": return new ElectronicSaleProcessor();
            default: throw new IllegalArgumentException("Invalid category: " + category);
        }
    }
}

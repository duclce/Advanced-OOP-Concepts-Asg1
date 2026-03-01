package com.ecommerce.factory;

import com.ecommerce.entity.enums.Category;
import com.ecommerce.service.SaleProcessor;


import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

public final class SaleFactory {
    private final Map<Category, SaleProcessor> registry = new ConcurrentHashMap<>();

    public SaleFactory() {
        ServiceLoader<SaleProcessor> loader = ServiceLoader.load(SaleProcessor.class);
        for(SaleProcessor p : loader){
            Category category = Objects.requireNonNull(p.category(),"processor.category()");
            if(registry.putIfAbsent(category,p) != null){
                throw new IllegalStateException("Duplicate category: "+category);
            }
        }
    }

    public SaleProcessor create(Category category) {
        SaleProcessor s = registry.get(category);
        if(s==null) throw new IllegalArgumentException("Unsupported category: "+category);
        return s;
    }

}

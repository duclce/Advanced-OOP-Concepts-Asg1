package com.ecommerce.service.impl;

import com.ecommerce.entity.Product;
import com.ecommerce.repository.InMemoryProductRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.ValidateService;

import java.util.List;


public class ValidateServiceImpl implements ValidateService {
    private final ProductRepository productRepository;

    public ValidateServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public boolean check(List<String> productIds) {
        for(String productId : productIds){
            if(checkAvailable(productId) && checkStock(productId)){
                return true;
            }

        }
        return false;
    }

    public boolean checkAvailable(String productId){
        Product product = productRepository.findById(productId);
        if(product == null){
            System.out.println("ERROR: Product not found: " + productId);
            return false;
        }
        else return true;
    }

    public boolean checkStock(String productId){
        List<Product> products = productRepository.findAll();
        for(Product product : products){
            if(product.getStock() <= 0){
                System.out.println("ERROR: Out of stock: " + product.getStock());
                return false;
            }
            if(product.getProductId().equals(productId)){
            }
        }
        return true;
    }


}

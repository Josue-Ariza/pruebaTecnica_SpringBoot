package com.superMercado.domain.service;

import com.superMercado.domain.Product;
import com.superMercado.domain.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAll(){
        return productRepository.getAll();

    }

    public Optional<Product> getProduct(int productId){

        return productRepository.getProduct(productId);

    }



    public boolean delete(int productId){
        return getProduct(productId).map(product -> {
            productRepository.delete(productId);
            return  true;
        }).orElse(false);
    }

}

package com.application.CategoryProduct.service;

// import java.util.Locale.Category;
import com.application.CategoryProduct.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// import com.application.CategoryProduct.entity.Product;
import com.application.CategoryProduct.repository.ProductRepository;
import java.util.*;
@Service
public class ProductService {


    @Autowired
    public ProductRepository productRepository;


    //create
    public Product addProduct(Product product){
        return productRepository.save(product);
    }

    //read
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }


    //update
    public Product updateProduct(Long id,Product newProduct){
        Product existingProduct=productRepository.findById(id)
            .orElseThrow(()-> new RuntimeException("Product with "+id+"not exists"));

        existingProduct.setName(newProduct.getName());
        existingProduct.setDescription(newProduct.getDescription());
        existingProduct.setPrice(newProduct.getPrice());
        existingProduct.setStock(newProduct.getStock());

        return productRepository.save(existingProduct);
    }


    //delete
    public String removeProduct(Long id){
        productRepository.deleteById(id);
        return "Product removed succesfully";
    }
}

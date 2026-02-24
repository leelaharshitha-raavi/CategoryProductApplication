
package com.application.CategoryProduct.service;

import java.util.List;

// import java.util.Locale.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// import org.springframework.web.bind.annotation.PostMapping;

import com.application.CategoryProduct.entity.Category;
import com.application.CategoryProduct.repository.CategoryRepository;

@Service
public class CategoryService {

    
    @Autowired
private CategoryRepository categoryRepository;


        //Create
        public Category saveCategory(Category category){
            return categoryRepository.save(category);
        }

        //Read
        public List<Category> getAllCategories(){
            return categoryRepository.findAll();
        }


        //update
        public Category updateCategory(Long id,Category newCategory){
            Category existingCategory=categoryRepository.findById(id)
                 .orElseThrow(()->new RuntimeException("Category with +"+id+"not exist"));
                 
            existingCategory.setName(newCategory.getName());
            existingCategory.setDescription(newCategory.getDescription());

            return categoryRepository.save(existingCategory);
        }



        //delete
        public void removeCategory(Long id){
            categoryRepository.deleteById(id);
        }
        
}

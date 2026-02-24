package com.application.CategoryProduct.repository;

// import java.util.Locale.Category;
import com.application.CategoryProduct.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CategoryRepository extends JpaRepository <Category,Long>{

}
package com.Ecommerce.controller.admin;


import com.Ecommerce.dto.CategoryDto;
import com.Ecommerce.entity.Category;
import com.Ecommerce.services.admin.category.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

//    @PostMapping("/category")
//    public ResponseEntity<Category> createCategory(@RequestBody CategoryDto categoryDto){
//        System.out.println(categoryDto + " categoryDto");
//        Category category = categoryService.createCategory(categoryDto);
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(category);
//    }

    @PostMapping("/category")
    public ResponseEntity<Category> createCategory(@RequestBody CategoryDto categoryDto){
        System.out.println(categoryDto + " categoryDto");
//        System.out.println("CategoryDto object: " + categoryDto);
//        System.out.println("Name: " + categoryDto.getName());
//        System.out.println("Description: " + categoryDto.getDescription());

        Category category = categoryService.createCategory(categoryDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }


    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories(){
        return  ResponseEntity.ok(categoryService.getAllCategories());
    }


}

package com.Ecommerce.services.admin.category;

import com.Ecommerce.dto.CategoryDto;
import com.Ecommerce.entity.Category;
import com.Ecommerce.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements  CategoryService {


    @Autowired
    private CategoryRepository dbCategory;


    @Override
    public Category createCategory(CategoryDto categoryDto) {
        System.out.println(categoryDto + " dto Impl");
        Category category = new Category();
        category.setName(categoryDto.getName());
        category.setDescription(categoryDto.getDescription());

        return dbCategory.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return dbCategory.findAll();
    }
}

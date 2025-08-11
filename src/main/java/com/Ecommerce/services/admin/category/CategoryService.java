package com.Ecommerce.services.admin.category;

import com.Ecommerce.dto.CategoryDto;
import com.Ecommerce.entity.Category;
import java.util.*;

public interface CategoryService {

    public Category createCategory(CategoryDto categoryDto);
    public List<Category> getAllCategories();
}

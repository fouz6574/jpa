package com.example.jpa.Service;

import com.example.jpa.Model.Category;
import com.example.jpa.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    public String addCategory(Category category) {

        Category existing = categoryRepository.findById(category.getId()).orElse(null);
        if (existing != null) {
            return "its doublict";
        }

        categoryRepository.save(category);
        return "added";
    }

    public String updateCategory(String id, Category category) {

        Category oldCategory = categoryRepository.findById(id).orElse(null);
        if (oldCategory == null) {
            return "not found";
        }

        oldCategory.setName(category.getName());

        categoryRepository.save(oldCategory);
        return "updated";
    }

    public String deleteCategory(String id) {

        Category oldCategory = categoryRepository.findById(id).orElse(null);
        if (oldCategory == null) {
            return "not found";
        }

        categoryRepository.delete(oldCategory);
        return "deleted";
    }
}

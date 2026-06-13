package com.productlist.CRUD.service;

import com.productlist.CRUD.dto.CategoryDTO;
import com.productlist.CRUD.entity.Category;
import com.productlist.CRUD.exception.CategoryAlreadyExistsException;
import com.productlist.CRUD.mapper.CategoryMapper;
import com.productlist.CRUD.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Optional<Category> optionalCategory = categoryRepository.findByName(categoryDTO.getName());
        if (optionalCategory.isPresent()){
            throw new CategoryAlreadyExistsException("Category " + categoryDTO.getName() + " already exists.");
        }

        Category category = CategoryMapper.toCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);
    }


    public List<CategoryDTO> getAllCategories(){
        return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();

    }

    public CategoryDTO getCategoryById(Long id){
       Category category = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category is not found"));
       return CategoryMapper.toCategoryDTO(category);
    }

    public String deleteCategoryById(Long id){
        categoryRepository.deleteById(id);
        return "Category" + id + "is successfully deleted";
    }

}

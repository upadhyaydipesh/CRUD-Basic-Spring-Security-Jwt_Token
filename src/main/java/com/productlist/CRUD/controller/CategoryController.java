package com.productlist.CRUD.controller;

import com.productlist.CRUD.dto.CategoryDTO;
import com.productlist.CRUD.entity.Category;
import com.productlist.CRUD.repository.CategoryRepository;
import com.productlist.CRUD.service.CategoryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Category REST API operation",
        description = "Perform CREATE,READ,UPDATE and DELETE operations"
)
@RestController
@RequestMapping("api/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;
    private CategoryRepository categoryRepository;
    //create categories
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO){
           CategoryDTO savedCategory = categoryService.createCategory(categoryDTO);
           return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);

        }



    @GetMapping("/getCategories")
    public List<CategoryDTO> getAllCategories(){
          return categoryService.getAllCategories() ;
    }

    @GetMapping("/{id}")
    public CategoryDTO categoryById(@PathVariable Long id){
           return categoryService.getCategoryById(id);
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String deleteCategoryById(@PathVariable Long id){
           return categoryService.deleteCategoryById(id);
    }

}

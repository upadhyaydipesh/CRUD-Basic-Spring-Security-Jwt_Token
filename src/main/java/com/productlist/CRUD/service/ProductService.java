package com.productlist.CRUD.service;

import com.productlist.CRUD.dto.ProductDTO;
import com.productlist.CRUD.entity.Category;
import com.productlist.CRUD.entity.Product;
import com.productlist.CRUD.exception.CategoryNotFoundException;
import com.productlist.CRUD.mapper.ProductMapper;
import com.productlist.CRUD.repository.CategoryRepository;
import com.productlist.CRUD.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    public ProductDTO createProduct(ProductDTO productDTO){
          Category category = categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(()-> new CategoryNotFoundException("Category " + productDTO.getCategoryId()+ " not found"));
          Product product = ProductMapper.toProductEntity(productDTO,category);
          product = productRepository.save(product);
          return ProductMapper.toProductDTO(product);
    }

    public List<ProductDTO> getAllProducts(){
       return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }

    public ProductDTO getProductById(Long id){
       Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("product is not found"));
       return ProductMapper.toProductDTO(product);
    }

    public String deleteProductById(Long id){
        productRepository.deleteById(id);
        return "Product with id " + id + " is successfully deleted";
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO){
        Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found"));
        Category category = categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(()-> new RuntimeException("Category is not found"));
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        productRepository.save(product);
        return ProductMapper.toProductDTO(product);
    }


}

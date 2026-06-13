package com.productlist.CRUD.controller;

import com.productlist.CRUD.dto.ProductDTO;
import com.productlist.CRUD.repository.ProductRepository;
import com.productlist.CRUD.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Product REST API operation",
        description = "Perform CREATE,READ,UPDATE and WRITE operation"
)
@RestController
@RequestMapping("api/products")
@AllArgsConstructor
public class ProductController {

    private ProductService productService;

    @Operation(
            summary = "This api create new product",
            description = "creating new product"
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PostMapping("/create")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO){
        return new ResponseEntity<>(productService.createProduct(productDTO), HttpStatus.CREATED) ;
    }

    @Operation(
            summary = "This api fetch all products",
            description = "Fetching all products"
    )
    @GetMapping("/getProducts")
    public List<ProductDTO> getAllProducts(){
       return productService.getAllProducts();
    }

    @Operation(
            summary = "This api fetch product by ID",
            description = "Fetching product by ID"
    )
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);

    }

    @Operation(
            summary = "This api delete product by ID",
            description = "Deleting Product By ID"
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @DeleteMapping("/delete/{id}")
    public String deleteProductById(@PathVariable Long id){
        return productService.deleteProductById(id);
    }

    @Operation(
            summary = "This api update product",
            description = "Update Product By Id"
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PutMapping("/update/{id}")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO){
        return productService.updateProduct(id, productDTO);
    }
}

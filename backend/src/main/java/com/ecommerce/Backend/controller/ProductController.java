package com.ecommerce.Backend.controller;
import com.ecommerce.Backend.config.AppConstants;
import com.ecommerce.Backend.dto.ProductReqDTO;
import com.ecommerce.Backend.dto.ProductResDTO;
import com.ecommerce.Backend.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductReqDTO> addProduct(@Valid @RequestBody ProductReqDTO productReqDTO, @PathVariable Long categoryId) {
        ProductReqDTO savedproductReqDTO = service.addProduct(productReqDTO, categoryId);
        return new ResponseEntity<>(savedproductReqDTO, HttpStatus.CREATED);
    }

    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResDTO> getProductsByCategory(@PathVariable Long categoryId, @RequestParam(name = "PageNumber",defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,required = false) Integer pageNumber,
                                                               @RequestParam(name="PageSize",defaultValue = AppConstants.DEFAULT_PAGE_SIZE,required = false) Integer pageSize,
                                                               @RequestParam(name="sortBy",defaultValue = AppConstants.PRODUCT_SORT_BY,required = false) String sortBy,
                                                               @RequestParam(name="sortDir",defaultValue = AppConstants.DEFAULT_SORT_DIR,required = false) String sortDir){
        ProductResDTO productResDTO=service.getProductsByCategory(categoryId,pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(productResDTO,HttpStatus.OK);
    }

    @GetMapping("/public/products/keyword/{keyword}")
    public ResponseEntity<ProductResDTO> getProductsByCategory(@PathVariable String keyword, @RequestParam(name = "PageNumber",defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,required = false) Integer pageNumber,
                                                               @RequestParam(name="PageSize",defaultValue = AppConstants.DEFAULT_PAGE_SIZE,required = false) Integer pageSize,
                                                               @RequestParam(name="sortBy",defaultValue = AppConstants.PRODUCT_SORT_BY,required = false) String sortBy,
                                                               @RequestParam(name="sortDir",defaultValue = AppConstants.DEFAULT_SORT_DIR,required = false) String sortDir){
        ProductResDTO productResDTO=service.getProductsByKeyword(keyword,pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(productResDTO,HttpStatus.FOUND);

    }

    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductReqDTO> updateProduct(@Valid @RequestBody ProductReqDTO productReqDTO, @PathVariable Long productId){
        ProductReqDTO updateProductDTO=  service.UpdateProduct(productReqDTO, productId);
        return new ResponseEntity<>(updateProductDTO,HttpStatus.OK);
    }

    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<ProductReqDTO> DeleteProduct(@PathVariable Long productId){
        ProductReqDTO deletedProduct=service.deleteById(productId);
        return new ResponseEntity<>(deletedProduct,HttpStatus.OK);
    }

    @PutMapping("products/{productId}/image")
    public ResponseEntity<ProductReqDTO> updateProductImage(@PathVariable Long productId, @RequestParam("image")MultipartFile image){
        ProductReqDTO updatedProduct=service.updateProductImage(productId,image);
        return new ResponseEntity<>(updatedProduct,HttpStatus.OK);

    }
    //Pagination and sorting
    @GetMapping("public/products/pagination")
    public ResponseEntity<ProductResDTO> getProductsByPagination(
            @RequestParam(name = "PageNumber",defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(name="PageSize",defaultValue = AppConstants.DEFAULT_PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(name="sortBy",defaultValue = AppConstants.PRODUCT_SORT_BY,required = false) String sortBy,
            @RequestParam(name="sortDir",defaultValue = AppConstants.DEFAULT_SORT_DIR,required = false) String sortDir
    ){
        ProductResDTO productResDTO=service.getAllProducts(pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(productResDTO,HttpStatus.OK);
    }
}

package com.ecommerce.Backend.service;

import com.ecommerce.Backend.dto.ProductReqDTO;
import com.ecommerce.Backend.dto.ProductResDTO;
import lombok.SneakyThrows;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {
    ProductReqDTO addProduct(Long categoryId, ProductReqDTO product);

    ProductResDTO getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder, String keyword, String category);

    ProductResDTO searchByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductResDTO searchProductByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductReqDTO updateProduct(Long productId, ProductReqDTO product);

    ProductReqDTO deleteProduct(Long productId);

    ProductReqDTO updateProductImage(Long productId, MultipartFile image) throws IOException;

    ProductResDTO getAllProductsForAdmin(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductResDTO getAllProductsForSeller(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
}

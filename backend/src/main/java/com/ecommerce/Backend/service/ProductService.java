package com.ecommerce.Backend.service;

import com.ecommerce.Backend.dto.ProductReqDTO;
import com.ecommerce.Backend.dto.ProductResDTO;
import org.springframework.web.multipart.MultipartFile;

public interface ProductService {
    ProductReqDTO UpdateProduct(ProductReqDTO productReqDTO, Long productId);
    ProductReqDTO addProduct(ProductReqDTO productReqDTO, Long categoryId);

    ProductResDTO getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);

    ProductResDTO getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir);

    ProductResDTO getProductsByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortDir);

    ProductReqDTO deleteById(Long productId);

    ProductReqDTO updateProductImage(Long productId, MultipartFile image);

}

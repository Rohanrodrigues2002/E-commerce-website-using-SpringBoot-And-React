package com.ecommerce.Backend.service;

import com.ecommerce.Backend.dto.ReqDto;
import com.ecommerce.Backend.dto.ResDto;
import com.ecommerce.Backend.exeption.ResourceNotFoundException;

public interface CategoryService {
    ResDto getAllCategories(Integer pageNumber,Integer pageSize,String sortBy,String sortDir);
    ReqDto createCategory(ReqDto reqDto);

    ReqDto deleteCategory(Long categoryId) throws ResourceNotFoundException;

    ReqDto updateCategory(ReqDto reqDto, Long categoryId) throws ResourceNotFoundException;

}

package com.ecommerce.Backend.service;

import com.ecommerce.Backend.dto.ReqDto;
import com.ecommerce.Backend.dto.ResDto;
import com.ecommerce.Backend.exeption.APIException;
import com.ecommerce.Backend.exeption.ResourceNotFoundException;
import com.ecommerce.Backend.model.Category;
import com.ecommerce.Backend.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ResDto getAllCategories(Integer pageNumber,Integer pageSize,String sortBy,String sortDir) {
        Sort sortByOrder= sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();
        Pageable pageDetails= (Pageable) PageRequest.of(pageNumber,pageSize,sortByOrder);
        Page<Category> categoryPage=categoryRepository.findAll(pageDetails);
        List<Category> categories= categoryPage.getContent();
        if (categories.isEmpty())
            throw new APIException("No item found in Category");
        List<ReqDto> reqDto=categories.stream()
                .map(category -> modelMapper.map(category,ReqDto.class))
                .toList();
        ResDto resDto=new ResDto();
        resDto.setContent(reqDto);
        resDto.setPageNumber(categoryPage.getNumber());
        resDto.setPageSize(categoryPage.getSize());
        resDto.setTotalElements(categoryPage.getTotalElements());
        resDto.setTotalPages(categoryPage.getTotalPages());
        resDto.setLastPage(categoryPage.isLast());
        return resDto;
    }


    @Override
    public ReqDto createCategory(ReqDto reqDto) {
        Category category=modelMapper.map(reqDto,Category.class);
        Category CategoryFromDB = categoryRepository.findByCategoryName(reqDto.getCategoryName());
        if (CategoryFromDB != null)
            throw new APIException("Category with the name " + reqDto.getCategoryName() + " already exists !!!");
        Category savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory,ReqDto.class);
    }


    @Override
    public ReqDto deleteCategory(Long categoryId) {
        Category category = null;
        try {
            category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId", String.valueOf(categoryId)));
        } catch (ResourceNotFoundException e) {
            throw new APIException("Category ID " + category.getCategoryId() + " does not exists !!!");
        }
        categoryRepository.delete(category);
        return modelMapper.map(category,ReqDto.class);
    }



    @Override
    public ReqDto updateCategory(ReqDto reqDto, Long categoryId) {
        Category savedCategory = null;
        try {
            savedCategory = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException("categoryId", "Category", String.valueOf(categoryId)));
        } catch (ResourceNotFoundException e) {
            throw new APIException("Category ID " + reqDto.getCategoryId() + " does not exists !!!");
        }
        Category category = modelMapper.map(reqDto,Category.class);
        category.setCategoryId(categoryId);
        savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory,ReqDto.class);
    }
}
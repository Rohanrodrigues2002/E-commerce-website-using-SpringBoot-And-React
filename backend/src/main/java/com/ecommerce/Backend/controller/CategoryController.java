package com.ecommerce.Backend.controller;

import com.ecommerce.Backend.config.AppConstants;
import com.ecommerce.Backend.dto.ReqDto;
import com.ecommerce.Backend.dto.ResDto;
import com.ecommerce.Backend.exeption.ResourceNotFoundException;
import com.ecommerce.Backend.service.CategoryService;
import jakarta.validation.Valid;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;
    @GetMapping("/echo")
    public ResponseEntity<String> echoMessage(@RequestParam(name="message", defaultValue = "please type something") String message){
        return new ResponseEntity<>("Echoed message: "+message,HttpStatus.OK);
    }

    @GetMapping("/public/categories")
    //@RequestMapping(value = "/public/categories", method = RequestMethod.GET)
    public ResponseEntity<ResDto> getAllCategories(@RequestParam(name = "PageNumber",defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,required = false) Integer pageNumber,
                                                   @RequestParam(name="PageSize",defaultValue = AppConstants.DEFAULT_PAGE_SIZE,required = false) Integer pageSize,
                                                   @RequestParam(name="sortBy",defaultValue = AppConstants.CATEGORY_SORT_BY,required = false) String sortBy,
                                                   @RequestParam(name="sortDir",defaultValue = AppConstants.DEFAULT_SORT_DIR,required = false) String sortDir)
    {
        ResDto resDto = categoryService.getAllCategories(pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(resDto, HttpStatus.OK);
    }

    @PostMapping("/public/categories")
    //@RequestMapping(value = "/public/categories", method = RequestMethod.POST)
    public ResponseEntity<ReqDto> createCategory(@Valid @RequestBody ReqDto reqDto){
        ReqDto savedCategory = categoryService.createCategory(reqDto);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    @SneakyThrows
    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<ReqDto> deleteCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(categoryService.deleteCategory(categoryId));
    }

    @SneakyThrows
    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<ReqDto> updateCategory(@RequestBody ReqDto reqDto,
                                                 @PathVariable Long categoryId) {

            ReqDto savedCategory = categoryService.updateCategory(reqDto, categoryId);
            return new ResponseEntity<>(savedCategory  , HttpStatus.OK);
    }
}
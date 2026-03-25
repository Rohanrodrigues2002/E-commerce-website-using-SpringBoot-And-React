package com.ecommerce.Backend.service;

import com.ecommerce.Backend.dto.ProductReqDTO;
import com.ecommerce.Backend.dto.ProductResDTO;
import com.ecommerce.Backend.exeption.APIException;
import com.ecommerce.Backend.exeption.ResourceNotFoundException;
import com.ecommerce.Backend.model.Category;
import com.ecommerce.Backend.model.Product;
import com.ecommerce.Backend.repository.CategoryRepository;
import com.ecommerce.Backend.repository.ProductRepository;
import lombok.SneakyThrows;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import java.util.stream.Collectors;


@Service
public class ProductServiceImpl  implements ProductService{
    @Autowired
    ProductRepository pRepo;

    @Autowired
    FileService fileService;

    @Autowired
    CategoryRepository cRepo;

    @Autowired
    ModelMapper modelMapper;

    @Value("${product.image.path}")
    private String path;

    @SneakyThrows
    @Override
    public ProductReqDTO UpdateProduct(ProductReqDTO productReqDTO, Long productId) {
        Product productFromDB=pRepo.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("Product","productId", String.valueOf(productId)));
        Product product=modelMapper.map(productReqDTO, Product.class);
        productFromDB.setProductName(product.getProductName());
        productFromDB.setDescription(product.getDescription());
        productFromDB.setQuantity(product.getQuantity());
        productFromDB.setDiscount(product.getDiscount());
        productFromDB.setPrice(product.getPrice());
        double specialPrice=product.getPrice()-(product.getPrice()*product.getDiscount()/100);
        product.setSpecialPrice(specialPrice);

        Product updatedProduct=pRepo.save(productFromDB);
        return modelMapper.map(updatedProduct, ProductReqDTO.class);

    }

    @SneakyThrows
    @Override
    public ProductReqDTO addProduct(ProductReqDTO productReqDTO, Long categoryId) {
        Category category=cRepo.findById(categoryId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Category","categoryId", String.valueOf(categoryId)));
        boolean isProductUpdated=true;
        List<Product> products=category.getProducts();
        for (Product value : products) {
            if (value.getProductName().equalsIgnoreCase(productReqDTO.getProductName())) {
                isProductUpdated = false;
                break;
            }
        }
        if (isProductUpdated) {
            Product product = modelMapper.map(productReqDTO, Product.class);
            product.setImage("default.png");
            product.setCategory(category);
            double specialPrice = product.getPrice() - (product.getPrice() * product.getDiscount() / 100);
            product.setSpecialPrice(specialPrice);
            Product savedProduct = pRepo.save(product);
            return modelMapper.map(savedProduct, ProductReqDTO.class);
        }else{
            throw new APIException("Product with name "+productReqDTO.getProductName()+" already exists in category "+category.getCategoryName());
        }
    }

    @Override
    public ProductResDTO getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Sort sortByOrder=sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();

        Pageable PageDetails= PageRequest.of(pageNumber,pageSize,sortByOrder);
        Page<Product> pageProducts= pRepo.findAll(PageDetails);

        List<Product> products= pageProducts.getContent();
        List<ProductReqDTO> productReqDTOS=products.stream()
                .map(product-> modelMapper.map(product, ProductReqDTO.class))
                .collect(Collectors.toList());
        if(products.isEmpty()){
            throw new APIException("No products found in the database");
        }

        ProductResDTO productResDTO=new ProductResDTO();
        productResDTO.setContent(productReqDTOS);
        productResDTO.setPageNumber(pageProducts.getNumber());
        productResDTO.setPageSize(pageProducts.getSize());
        productResDTO.setTotalElements(pageProducts.getTotalElements());
        productResDTO.setTotalPages(pageProducts.getTotalPages());
        productResDTO.setLastPage(pageProducts.isLast());
        return productResDTO;
    }

    @SneakyThrows
    @Override
    public ProductResDTO getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Category category=cRepo.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category","categoryId", String.valueOf(categoryId)));
        Sort sortByOrder=sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();

        Pageable PageDetails= PageRequest.of(pageNumber,pageSize,sortByOrder);
        Page<Product> pageProducts= pRepo.findByCategoryOrderByPriceAsc(category,PageDetails);
        List<Product> products= pageProducts.getContent();
        List<ProductReqDTO> productReqDTOS=products.stream()
                .map(product-> modelMapper.map(product, ProductReqDTO.class))
                .collect(Collectors.toList());
        if (products.size()== 0){
            throw new APIException("Products with keyword"+category.getCategoryName()+" not found in the database");
        }
        ProductResDTO productResDTO=new ProductResDTO();
        productResDTO.setContent(productReqDTOS);
        productResDTO.setPageNumber(pageProducts.getNumber());
        productResDTO.setPageSize(pageProducts.getSize());
        productResDTO.setTotalElements(pageProducts.getTotalElements());
        productResDTO.setTotalPages(pageProducts.getTotalPages());
        productResDTO.setLastPage(pageProducts.isLast());
        return productResDTO;
    }

    @Override
    public ProductResDTO getProductsByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Sort sortByOrder=sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();

        Pageable PageDetails= PageRequest.of(pageNumber,pageSize,sortByOrder);
        Page<Product> pageProducts= pRepo.findByProductNameLikeIgnoreCase('%'+keyword+'%',PageDetails);
        List<Product> products= pageProducts.getContent();
        List<ProductReqDTO> productReqDTOS=products.stream()
                .map(product-> modelMapper.map(product, ProductReqDTO.class))
                .collect(Collectors.toList());
        if (products.size()== 0){
            throw new APIException("Products with keyword "+keyword+" not found in the database");
        }

        ProductResDTO productResDTO=new ProductResDTO();
        productResDTO.setContent(productReqDTOS);
        productResDTO.setContent(productReqDTOS);
        productResDTO.setPageNumber(pageProducts.getNumber());
        productResDTO.setPageSize(pageProducts.getSize());
        productResDTO.setTotalElements(pageProducts.getTotalElements());
        productResDTO.setTotalPages(pageProducts.getTotalPages());
        productResDTO.setLastPage(pageProducts.isLast());
        return productResDTO;
    }

    @SneakyThrows
    @Override
    public ProductReqDTO deleteById(Long productId) {
        Product productFromDB=pRepo.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("Product","productId", String.valueOf(productId)));
        pRepo.delete(productFromDB);
        return modelMapper.map(productFromDB, ProductReqDTO.class);
    }

    @SneakyThrows
    @Override
    public ProductReqDTO updateProductImage(Long productId, MultipartFile image) {
        Product productFromDB=pRepo.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("Product","productId", String.valueOf(productId)));
        String fileName=fileService.uploadImage(path,image);
        productFromDB.setImage(fileName);
        Product updatedProduct=pRepo.save(productFromDB);
        return modelMapper.map(updatedProduct,ProductReqDTO.class);

    }

}


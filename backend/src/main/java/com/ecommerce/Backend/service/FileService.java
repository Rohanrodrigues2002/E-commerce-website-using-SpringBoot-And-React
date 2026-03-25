package com.ecommerce.Backend.service;

import lombok.SneakyThrows;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    @SneakyThrows
    String uploadImage(String path, MultipartFile file);
}

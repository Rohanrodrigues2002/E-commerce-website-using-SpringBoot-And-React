package com.ecommerce.Backend.service;

import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService{
    @SneakyThrows
    @Override
    public String uploadImage(String path, MultipartFile file)  {
        String OriginalFileName=file.getOriginalFilename();

        String randomId= UUID.randomUUID().toString();
        String fileName=randomId.concat(OriginalFileName.substring(OriginalFileName.lastIndexOf('.')));
        String filePath=path+ File.separator+fileName;
        File folder=new File(path);
        if(!folder.exists())
            folder.mkdirs();
        Files.copy(file.getInputStream(), Paths.get(filePath));
        return fileName;
    }
}

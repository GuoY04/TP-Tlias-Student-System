package com.itheima.controller;

import com.itheima.Util.AliyunOSSOperator;
import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

//    @PostMapping("/upload")
//    public Result upload(MultipartFile file) throws Exception{
//        log.info("文件上传：{}",file);
//
//        if(!file.isEmpty()){
//
//            String originalFileName = file.getOriginalFilename();
//            String extName = originalFileName.substring(originalFileName.lastIndexOf("."));
//            String uniqueFileName = UUID.randomUUID().toString().replace("-","") + extName;
//
//            File targetFile = new File(UPLOAD_DIR + uniqueFileName);
//
//            if(!targetFile.getParentFile().exists()){
//                targetFile.getParentFile().mkdirs();
//            }
//            file.transferTo(targetFile);
//        }
//        return Result.success();
//    }

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception{

        log.info("上传文件：{}", file);
        if (!file.isEmpty()) {
            String originalFilename = file.getOriginalFilename();
            String extName = originalFilename.substring(originalFilename.lastIndexOf("."));
            String uniqueFileName = UUID.randomUUID().toString().replace("-", "") + "." + extName;
            String url = aliyunOSSOperator.upload(file.getBytes(), uniqueFileName);
            return Result.success(url);
        }
        return Result.error("上传失败");

    }

}

package com.shop.electronicshop.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileUtils {

    public static String saveImageToFolder(String folder, String uploadDirName, MultipartFile file) {
        try {
            // Lấy tên file gốc
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || originalFilename.isEmpty()) {
                throw new RuntimeException("Tên file không hợp lệ");
            }

            // Tạo tên file mới
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
            String filename = timestamp + "_" + originalFilename;

            // Chuẩn hóa thư mục
            String baseDir = System.getProperty("user.dir");
            Path uploadDir = Paths.get(baseDir, uploadDirName, folder).toAbsolutePath();

            // Tạo thư mục nếu chưa có
            Files.createDirectories(uploadDir);

            // Đường dẫn file
            Path filePath = uploadDir.resolve(filename);

            // Lưu file
            file.transferTo(filePath.toFile());

            // Trả về đường dẫn lưu trong DB
            return folder + "/" + filename;

        } catch (IOException e) {
            throw new RuntimeException("Upload ảnh thất bại", e);
        }
    }
}

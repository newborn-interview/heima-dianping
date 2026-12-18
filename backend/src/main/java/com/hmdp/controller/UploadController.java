package com.hmdp.controller;

import cn.hutool.core.util.StrUtil;
import com.hmdp.dto.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("upload")
public class UploadController {
    private final Path uploadDir;

    public UploadController(@Value("${hmdp.upload-dir:uploads/blogs}") String uploadDir) {
        this.uploadDir = Paths.get(uploadDir).toAbsolutePath();
    }

    @PostMapping("blog")
    public Result uploadImage(@RequestParam("file") MultipartFile image) throws IOException {
        String suffix = StrUtil.subAfter(image.getOriginalFilename(), ".", true);
        if (suffix == null || !suffix.toLowerCase(Locale.ROOT).matches("jpe?g|png|gif|webp|bmp|avif|heic")) {
            return Result.fail("不支持的图片格式");
        }

        String name = UUID.randomUUID().toString();
        int hash = name.hashCode();
        String relativePath = String.format("%d/%d/%s.%s", hash & 0xF, (hash >> 4) & 0xF, name, suffix);
        Path target = uploadDir.resolve(relativePath);
        Files.createDirectories(target.getParent());
        try (InputStream input = image.getInputStream()) {
            Files.copy(input, target);
        }
        return Result.ok("/blogs/" + relativePath);
    }

    @GetMapping("/blog/delete")
    public Result deleteBlogImg(@RequestParam("name") String filename) throws IOException {
        if (!filename.matches("(?:/imgs)?/blogs/[0-9]{1,2}/[0-9]{1,2}/[a-f0-9-]{36}\\.[A-Za-z0-9]+")) {
            return Result.fail("错误的文件名称");
        }
        Files.deleteIfExists(uploadDir.resolve(filename.substring(filename.indexOf("/blogs/") + "/blogs/".length())));
        return Result.ok();
    }
}

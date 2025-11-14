package net.javaguides.project_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // Lấy đường dẫn gốc từ application.properties (ví dụ: "public")
    @Value("${file.upload-root}")
    private String uploadRoot;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path uploadPath = Paths.get(uploadRoot).toAbsolutePath();
        String absoluteUploadPath = uploadPath.toString();
        
        // Cấu hình resource handler
        // URL path: /uploads/** (Bất cứ thứ gì trong /uploads/)
        // Sẽ được ánh xạ tới thư mục vật lý: file:/[Đường dẫn tuyệt đối]/public/uploads/
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + absoluteUploadPath + "/uploads/");
    }
}
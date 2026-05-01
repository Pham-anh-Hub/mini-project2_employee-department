package miniproject2.miniproject2_employeedepartment.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String path = "D:\\JavaWeb App\\PTIT_CNTT1_IT210_Sessions\\PTIT_CNTT1_IT210_Session15\\MiniProject2_EmployeeDepartment\\src\\main\\resources\\static\\images\\";
        registry.addResourceHandler("/images/**").addResourceLocations("file:" + path);
    }
}

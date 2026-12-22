package in.learning.Intercepter.config;

import in.learning.Intercepter.interceptor.FirstLoggingIntercepter;
import in.learning.Intercepter.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    //public FirstLoggingIntercepter intercepter;
    public LoggingInterceptor loggingsInterceptor;
    public WebConfig(/*FirstLoggingIntercepter intercepter,*/
                     LoggingInterceptor loggingsInterceptor) {
//        this.intercepter = intercepter;

        this.loggingsInterceptor = loggingsInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(intercepter);
        registry.addInterceptor(loggingsInterceptor);
    }



}

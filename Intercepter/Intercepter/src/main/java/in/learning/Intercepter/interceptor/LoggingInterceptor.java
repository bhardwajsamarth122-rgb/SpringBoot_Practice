package in.learning.Intercepter.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler)
            throws Exception {

        System.out.println("<--------- Incoming request --------->");

        System.out.println("HTTP Method : "  + request.getMethod());
        System.out.println("HTTP URI : " + request.getRequestURI());
        System.out.println("HTTP Param : " + request.getQueryString());
        System.out.println("HTTP ip : " + request.getRemoteAddr());
        System.out.println("HTTP Header : " + request.getHeader("token"));

        if(handler instanceof HandlerMethod method){

            System.out.println("Controller Name : " + method.getBeanType().getName());
            System.out.println("Method Name : " + method.getMethod().getName());

        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                 @Nullable Exception ex) throws Exception {
        System.out.println("Response Status : " + response.getStatus());


    }

}

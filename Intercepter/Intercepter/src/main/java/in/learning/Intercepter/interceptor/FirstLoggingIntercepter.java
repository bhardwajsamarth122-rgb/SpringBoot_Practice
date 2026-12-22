package in.learning.Intercepter.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

//@Component
public class FirstLoggingIntercepter implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                              HttpServletResponse response,
                              Object handler){

        if(handler instanceof HandlerMethod method){

            String uri = request.getRequestURI();
            System.out.println("URI: " + uri);



            String controllerName = method.getBeanType().getName();
            String methodName = method.getMethod().getName();

            System.out.println("Controller Name : "+ controllerName);
            System.out.println("Method Name : "+ methodName);


            System.out.println("pre-handler Caller");

        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                            HttpServletResponse response,
                            Object handler,
                            @Nullable ModelAndView modelAndView) throws Exception {
        // model is for attachment of the html  pages and any other view !!

        System.out.println("post-handler Caller");
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                 HttpServletResponse response,
                                 Object handler,
                                 @Nullable Exception ex) throws Exception {
        System.out.println("after-handler Caller");
    }

    // postController will be called only when the controller is done with his job
    // after completion is called after the completion of the request

}

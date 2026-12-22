package in.samarth.filterDemo.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
@Order(1)
public class AuthenticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
                        throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String apiKey = req.getHeader("x-api-key");

        if(apiKey == null || !apiKey.equals("sam123getInside")){
            resp.setStatus(401);
            resp.setContentType("application/json");
            resp.getWriter().write(
                    "{" +
                            "   \"message\" : \"The API key is either not entered or not entered correctly\" \n " +
                    "}"
            );
            return;
        }

        chain.doFilter(request, response);



    }
}

package in.samarth.filterDemo.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
@Component
@Order(2)
public class ResponseBodyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {


        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(resp);

        chain.doFilter(request, wrapper);

        byte[] orgBodyByte = wrapper.getContentAsByteArray();

        String OrgBodyString = new String(orgBodyByte);
        String modifiedBodyString =
                """
                        {
                        "originalResponse" : %s,
                        "appName" : "Student Management Application"
                        }
                        """.formatted(OrgBodyString);

        wrapper.resetBuffer();
        wrapper.getWriter().write(modifiedBodyString);
        wrapper.copyBodyToResponse();

    }
}

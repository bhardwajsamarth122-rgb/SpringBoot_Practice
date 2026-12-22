package in.samarth;

import in.samarth.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.cglib.proxy.Dispatcher;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws LifecycleException {

        Tomcat tomcat = new  Tomcat();

        tomcat.setPort(8080);

        tomcat.getConnector();  // to connect to the port8080

        String contextPath = "";
        String baseDoc = new File("src/main/webapp").getAbsolutePath();

        Context context = tomcat.addContext(contextPath, baseDoc);

        // IOC Container app;
        AnnotationConfigWebApplicationContext springContext =
                new AnnotationConfigWebApplicationContext();

        springContext.register(WebConfig.class);

        // Dispatcher Servlet
        DispatcherServlet servlet = new DispatcherServlet(springContext);

        tomcat.addServlet(
                contextPath, "dispatcher", servlet);

        context.addServletMappingDecoded(
                "/", "dispatcher"
        );

        tomcat.start();

        System.out.println("Tomcat Started on Port 8080");
        // keep server running
        tomcat.getServer().await();


    }
}
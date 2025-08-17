package com.frontend;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

public class Main {
	public static void main(String[] args) throws Exception {
        ResourceConfig config = new ResourceConfig().packages("com.controller");
        ServletHolder servlet = new ServletHolder();
        
        ServletContextHandler context = new ServletContextHandler();
        context.setContextPath("/");
        context.addServlet(servlet, "/*");
        
        Server server = new Server(8080);
        server.setHandler(context);
        server.start();
        System.out.println("Server started on port 8080");
        server.join();
    }
	

}

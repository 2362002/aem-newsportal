package com.yamuna.newsportal.core.servlets;

import java.io.IOException;
import java.util.Random;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;

import org.osgi.service.component.annotations.Component;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.paths=/bin/randomGenerator",
                "sling.servlet.methods=GET"
        }
)

public class RandomGeneratorServlet extends SlingSafeMethodsServlet {   
    
    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        String type = request.getParameter("type");

        Random random = new Random();
        String result = "";

        if ("Number".equalsIgnoreCase(type)) {

            for (int i = 0; i < 6; i++) {
                result += random.nextInt(10);
            }

        } else if ("Letters".equalsIgnoreCase(type)) {

            for (int i = 0; i < 6; i++) {
                char letter = (char) ('A' + random.nextInt(26));
                result += letter;
            }

        } else if ("Random".equalsIgnoreCase(type)) {

            for (int i = 0; i < 3; i++) {
                result += random.nextInt(10);
            }

            for (int i = 0; i < 3; i++) {
                char letter = (char) ('A' + random.nextInt(26));
                result += letter;
            }
        }

        response.getWriter().write(result);
    }
}
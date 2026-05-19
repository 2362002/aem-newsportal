package com.yamuna.newsportal.core.servlets;

import java.io.IOException;
import javax.servlet.Servlet;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/getUserServlet",
        "sling.servlet.methods=GET"
    }
)
public class GetUserServlet extends SlingAllMethodsServlet {

    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        String path = request.getParameter("path");
        ResourceResolver resolver = request.getResourceResolver();

        try {
            Resource res = resolver.getResource(path);

            if (res != null) {
                ValueMap map = res.getValueMap();

                String json = "{"
                        + "\"name\":\"" + map.get("name", "") + "\","
                        + "\"email\":\"" + map.get("email", "") + "\","
                        + "\"mobile\":\"" + map.get("mobile", "") + "\""
                        + "}";

                response.getWriter().write(json);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


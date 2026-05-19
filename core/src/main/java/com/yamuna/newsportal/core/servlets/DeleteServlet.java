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
        "sling.servlet.paths=/bin/deleteServlet",
        "sling.servlet.methods=GET"
    }
)
public class DeleteServlet extends SlingAllMethodsServlet {

    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        String path = request.getParameter("path");
        ResourceResolver resolver = request.getResourceResolver();

        try {

            // SAFETY CHECK 1
            if (path == null || path.isEmpty()) {
                response.getWriter().write("Invalid path");
                return;
            }

            // SAFETY CHECK 2 (VERY IMPORTANT)
            if (!path.startsWith("/content/userdata")) {
                response.getWriter().write("Not allowed to delete this path");
                return;
            }

            Resource res = resolver.getResource(path);

            if (res != null) {
                resolver.delete(res);
                resolver.commit();
                response.getWriter().write("Deleted safely");
            } else {
                response.getWriter().write("Resource not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
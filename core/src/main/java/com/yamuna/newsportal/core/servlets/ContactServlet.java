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
        "sling.servlet.paths=/bin/contactServlet",
        "sling.servlet.methods=GET"
    }
)
public class ContactServlet extends SlingAllMethodsServlet {

    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String path = request.getParameter("path");

        ResourceResolver resolver = request.getResourceResolver();

        try {

            // UPDATE
            if (path != null && !path.isEmpty()) {

                Resource res = resolver.getResource(path);

                if (res != null) {
                    ModifiableValueMap map = res.adaptTo(ModifiableValueMap.class);
                    map.put("name", name);
                    map.put("email", email);
                    map.put("mobile", mobile);

                    resolver.commit();
                    response.getWriter().write("Updated");
                }

            } else {
                // CREATE

                Resource parent = resolver.getResource("/content/userdata");
                String nodeName = "user_" + System.currentTimeMillis();

                Resource newNode = resolver.create(parent, nodeName, null);

                ModifiableValueMap map = newNode.adaptTo(ModifiableValueMap.class);
                map.put("name", name);
                map.put("email", email);
                map.put("mobile", mobile);

                resolver.commit();
                response.getWriter().write("Created");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
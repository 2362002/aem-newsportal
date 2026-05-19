package com.yamuna.newsportal.core.servlets;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import com.yamuna.newsportal.core.services.Task15Service;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/task15",
        "sling.servlet.methods=GET"
    }
)
public class Task15Servlet extends SlingAllMethodsServlet{
    
    @Reference
    private Task15Service service;

    @Reference
    private ResourceResolverFactory resolverFactory;

    private static final String SUBSERVICE = "yamunaTE";

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        ResourceResolver resolver = null;

        try {
            Map<String, Object> param = new HashMap<>();
            param.put(ResourceResolverFactory.SUBSERVICE, SUBSERVICE);

            resolver = resolverFactory.getServiceResourceResolver(param);

            String pagePath = service.getPagePath();
            String clientId = service.getClientId();
            String apiToken = service.getApiToken();

            Resource resource = resolver.getResource(pagePath + "/jcr:content");

            if (resource != null) {

                ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

                map.put("clientId", clientId);
                map.put("apiToken", apiToken);

                resolver.commit();

                response.getWriter().write("Updated successfully");

            } else {
                response.getWriter().write("Invalid Page Path");
            }

        } catch (Exception e) {
            response.getWriter().write("Error: " + e.getMessage());
            e.printStackTrace();

        } finally {
            if (resolver != null && resolver.isLive()) {
                resolver.close();
            }
        }
    }
}

    

package com.yamuna.newsportal.core.servlets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.api.wrappers.ValueMapDecorator;
import org.osgi.service.component.annotations.Component;

import com.adobe.granite.ui.components.ds.DataSource;
import com.adobe.granite.ui.components.ds.SimpleDataSource;
import com.adobe.granite.ui.components.ds.ValueMapResource;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.resourceTypes=newsportal/components/datasource/images",
        "sling.servlet.methods=GET"
    }
)
public class ImageDropdownServlet extends SlingSafeMethodsServlet{
    
    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException {

        ResourceResolver resolver = request.getResourceResolver();

        String path = "/content/dam/newsportal/images";

        Resource resource = resolver.getResource(path);

        List<Resource> resourceList = new ArrayList<>();

        if (resource != null) {

            Iterator<Resource> children = resource.listChildren();

            while (children.hasNext()) {

                Resource child = children.next();

                String name = child.getName();
                String imagePath = child.getPath();

                ValueMap valueMap = new ValueMapDecorator(new HashMap<>());
                valueMap.put("text", name);
                valueMap.put("value", imagePath);

                resourceList.add(new ValueMapResource(resolver, new ResourceMetadata(), "nt:unstructured", valueMap));
            }
        }

        DataSource ds = new SimpleDataSource(resourceList.iterator());
        request.setAttribute(DataSource.class.getName(), ds);
    }
}

    

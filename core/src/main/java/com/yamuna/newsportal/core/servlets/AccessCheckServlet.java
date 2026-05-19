package com.yamuna.newsportal.core.servlets;

import java.io.IOException;
import java.util.Iterator;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ResourceResolver;

import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.jcr.Session;

import org.apache.jackrabbit.api.security.user.Authorizable;
import org.apache.jackrabbit.api.security.user.UserManager;
import org.apache.jackrabbit.api.security.user.Group;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/accesscheck",
        "sling.servlet.methods=GET"
    }
)
public class AccessCheckServlet extends SlingSafeMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Get ResourceResolver
            ResourceResolver resolver = request.getResourceResolver();

            // Get Session
            Session session = resolver.adaptTo(Session.class);

            // Get User ID
            String userId = session.getUserID();

            // Get UserManager
            UserManager userManager = resolver.adaptTo(UserManager.class);

            // Get Authorizable (User)
            Authorizable user = userManager.getAuthorizable(userId);

            boolean hasAccess = false;

            // Check Groups
            if (user != null) {
                for (Iterator<Group> it = user.memberOf(); it.hasNext();) {
                    Group group = it.next();

                    if ("access".equalsIgnoreCase(group.getID())) {
                        hasAccess = true;
                        break;
                    }
                }
            }

            // Response
            response.setContentType("text/plain");

            if (hasAccess) {
                response.getWriter().write("User '" + userId + "' has access");
            } else {
                response.getWriter().write("User '" + userId + "' doesn't have access");
            }

        } catch (Exception e) {
            response.getWriter().write("Error: " + e.getMessage());
        }
    }    
}
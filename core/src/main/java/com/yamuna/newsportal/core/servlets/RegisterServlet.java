package com.yamuna.newsportal.core.servlets;

import com.yamuna.newsportal.core.models.User;
import com.yamuna.newsportal.core.services.UserService;
import com.yamuna.newsportal.core.services.impl.UserServiceImpl;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/registerUser",
        "sling.servlet.methods=POST"
    }
)
public class RegisterServlet extends SlingAllMethodsServlet {

    private UserService userService = new UserServiceImpl();

    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = new User(fullname, email, password);

        boolean status = userService.registerUser(user);

        if (status) {
            response.getWriter().write("Registration successful");
        } else {
            response.getWriter().write("Registration failed or email already exists.");
        }
    }
}
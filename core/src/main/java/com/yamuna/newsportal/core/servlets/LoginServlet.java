package com.yamuna.newsportal.core.servlets;

import com.yamuna.newsportal.core.models.User;
import com.yamuna.newsportal.core.services.UserService;
import com.yamuna.newsportal.core.services.impl.UserServiceImpl;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/loginUser",
        "sling.servlet.methods=POST"
    }
)
public class LoginServlet extends SlingAllMethodsServlet {

    private UserService userService = new UserServiceImpl();

    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = userService.loginUser(email, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("loggedUser", user.getFullname());

            response.getWriter().write("Login successful");
        } else {
            response.getWriter().write("Invalid email or password");
        }
    }
}
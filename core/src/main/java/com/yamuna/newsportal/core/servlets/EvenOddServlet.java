package com.yamuna.newsportal.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.paths=/bin/evenodd",
                "sling.servlet.methods=GET"
        }
)
public class EvenOddServlet extends SlingAllMethodsServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/aemdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Bulli@236";

    @Override
    protected void doGet(SlingHttpServletRequest request,
                         SlingHttpServletResponse response) throws IOException {

        int number = Integer.parseInt(request.getParameter("num"));

        String result = (number % 2 == 0) ? "EVEN" : "ODD";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO number_check(number_value, result_type) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, number);
            ps.setString(2, result);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.getWriter().write("Saved successfully. Number " + number + " is " + result);
            } else {
                response.getWriter().write("Insert failed");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            response.getWriter().write("Database error: " + e.getMessage());
        }
    }
}
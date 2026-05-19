package com.yamuna.newsportal.core.models;

import javax.servlet.http.HttpSession;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Model;

@Model(adaptables = SlingHttpServletRequest.class)
public class SessionModel {

    private String userName;

    public SessionModel(SlingHttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            userName = (String) session.getAttribute("loggedUser");
        }
    }

    public String getUserName() {
        return userName;
    }
}
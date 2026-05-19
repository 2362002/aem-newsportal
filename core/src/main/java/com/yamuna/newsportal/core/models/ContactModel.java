package com.yamuna.newsportal.core.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.resource.*;
import org.apache.sling.models.annotations.*;

@Model(adaptables = Resource.class)
public class ContactModel {

    @org.apache.sling.models.annotations.injectorspecific.SlingObject
    private ResourceResolver resolver;

    private List<Resource> users = new ArrayList<>();

    @PostConstruct
    protected void init() {
        Resource parent = resolver.getResource("/content/userdata");

        if (parent != null) {
            Iterator<Resource> it = parent.listChildren();
            while (it.hasNext()) {
                users.add(it.next());
            }
        }
    }

    public List<Resource> getUsers() {
        return users;
    }
}
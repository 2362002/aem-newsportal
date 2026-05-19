package com.yamuna.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class TaskHeaderModel {
    
    @ValueMapValue
    private String text; 

    @ValueMapValue
    private String image;

    @ValueMapValue
    private boolean check;

    @ChildResource
    private List<Employees> employees;

    public String getText() {
        return text;
    }

    public String getImage() {
        return image;
    }

    public boolean isCheck() {
        return check;
    }

    public List<Employees> getEmployees() {
        return employees;
    }

}
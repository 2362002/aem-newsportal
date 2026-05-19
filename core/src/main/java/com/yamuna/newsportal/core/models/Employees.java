package com.yamuna.newsportal.core.models;



import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class)
public class Employees {

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String dob;

    public String getTitle() {
        return title;
    }

    public String getDob() {
        return dob;
    }
    
}

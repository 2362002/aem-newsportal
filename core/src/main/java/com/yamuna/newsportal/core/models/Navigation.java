package com.yamuna.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;

import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class)
public class Navigation {

    @ValueMapValue
    private String desktopIcon;

    @ValueMapValue
    private String mobileIcon;

    @ChildResource
    private List<NestedLinks> nestedLinks;

    public String getDesktopIcon() {
        return desktopIcon;
    }

    public String getMobileIcon() {
        return mobileIcon;
    }

    public List<NestedLinks> getNestedLinks() {
        return nestedLinks;
    }

}


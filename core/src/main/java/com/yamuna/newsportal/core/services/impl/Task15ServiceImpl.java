package com.yamuna.newsportal.core.services.impl;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.metatype.annotations.Designate;

import com.yamuna.newsportal.core.config.Task15Config;
import com.yamuna.newsportal.core.services.Task15Service;

@Component(service = Task15Service.class, immediate = true)
@Designate(ocd = Task15Config.class)
public class Task15ServiceImpl implements Task15Service{
    
    private String clientId;
    private String apiToken;
    private String pagePath;

    @Activate
    protected void activate(Task15Config config) {
        this.clientId = config.clientId();
        this.apiToken = config.apiToken();
        this.pagePath = config.pagePath();
    }

    public String getClientId() {
        return clientId;
    }

    public String getApiToken() {
        return apiToken;
    }

    public String getPagePath() {
        return pagePath;
    }

}


    


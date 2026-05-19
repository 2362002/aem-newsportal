package com.yamuna.newsportal.core.config;

import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.osgi.service.metatype.annotations.AttributeDefinition;

@ObjectClassDefinition(name = "Task-15 Configuration")
public @interface Task15Config {
    
    @AttributeDefinition(name = "Client ID")
    String clientId();

    @AttributeDefinition(name = "API Token")
    String apiToken();

    @AttributeDefinition(name = "Page Path")
    String pagePath();
}

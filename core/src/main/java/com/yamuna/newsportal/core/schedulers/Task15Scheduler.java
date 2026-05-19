package com.yamuna.newsportal.core.schedulers;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import org.apache.sling.api.resource.ResourceResolverFactory;
import org.apache.sling.api.resource.ResourceResolver;

import java.util.HashMap;
import java.util.Map;

@Component(
    service = Runnable.class,
    property = {
        "scheduler.expression=*/30 * * * * ?",  // runs every 30 sec
        "scheduler.concurrent=false"
    }
)
public class Task15Scheduler implements Runnable {

    @Reference
    private ResourceResolverFactory resolverFactory;

    private static final String SUBSERVICE = "yamunaTE";

    @Override
    public void run() {

        try {
            Map<String, Object> param = new HashMap<>();
            param.put(ResourceResolverFactory.SUBSERVICE, SUBSERVICE);

            ResourceResolver resolver = resolverFactory.getServiceResourceResolver(param);

            resolver.getResource("/bin/task15"); // trigger servlet

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

    

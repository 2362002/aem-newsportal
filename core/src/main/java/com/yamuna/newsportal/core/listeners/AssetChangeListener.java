package com.yamuna.newsportal.core.listeners;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import org.apache.sling.event.jobs.JobManager;

import org.osgi.service.event.Event;
import org.osgi.service.event.EventHandler;

@Component(
    service = EventHandler.class,
    immediate = true,
    property = {
        "event.topics=org/apache/sling/api/resource/Resource/CHANGED"
    }
)
public class AssetChangeListener implements EventHandler {
    @Reference
    private JobManager jobManager;

    @Override
    public void handleEvent(Event event) {

        String path = (String) event.getProperty("path");

        // Check if it's inside DAM path
        if (path != null && path.startsWith("/content/dam/newsportal/images")) {

            // Create Sling Job
            jobManager.addJob("asset/publish/job", 
                java.util.Collections.singletonMap("assetPath", path));

            System.out.println("Job created for asset: " + path);
        }
    }
}
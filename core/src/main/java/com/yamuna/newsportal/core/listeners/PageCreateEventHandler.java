package com.yamuna.newsportal.core.listeners;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventHandler;

import org.osgi.service.component.annotations.Reference;

import org.apache.sling.api.resource.*;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

@Component(
        service = EventHandler.class,
        immediate = true,
        property = {
                "event.topics=org/apache/sling/api/resource/Resource/ADDED"
        }
)
public class PageCreateEventHandler implements EventHandler {

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void handleEvent(Event event) {

        try {
            String path = (String) event.getProperty("path");

            // Accept all pages
            if (path != null && path.startsWith("/content")) {

                Map<String, Object> param = new HashMap<>();
                param.put(ResourceResolverFactory.SUBSERVICE, "yamunaTE");

                ResourceResolver resolver = resolverFactory.getServiceResourceResolver(param);

                Resource resource = resolver.getResource(path + "/jcr:content");

                if (resource != null) {

                    ModifiableValueMap props = resource.adaptTo(ModifiableValueMap.class);

                    String template = props.get("cq:template", String.class);

                    Calendar cal = Calendar.getInstance();

                    // Correct template check
                    if (template != null && template.contains("/conf/newsportal")) {

                        // Current date
                        props.put("expiryDate", cal);

                    } else {

                        // Previous date
                        cal.add(Calendar.DAY_OF_MONTH, -1);
                        props.put("expiryDate", cal);
                    }

                    resolver.commit();
                }

                resolver.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
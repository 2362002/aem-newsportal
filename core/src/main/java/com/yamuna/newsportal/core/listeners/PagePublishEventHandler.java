package com.yamuna.newsportal.core.listeners;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import org.apache.sling.api.resource.observation.ResourceChange;
import org.apache.sling.api.resource.observation.ResourceChangeListener;

import org.apache.sling.api.resource.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Component(
        service = ResourceChangeListener.class,
        property = {
                ResourceChangeListener.PATHS + "=/content",
                ResourceChangeListener.CHANGES + "=ADDED",
                ResourceChangeListener.CHANGES + "=CHANGED"
        }
)
public class PagePublishEventHandler implements ResourceChangeListener {

    private static final Logger log = LoggerFactory.getLogger(PagePublishEventHandler.class);

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void onChange(List<ResourceChange> changes) {

        for (ResourceChange change : changes) {

            String path = change.getPath();

            log.info("Change detected at: {}", path);

            updateProperty(path);
        }
    }

    private void updateProperty(String path) {

        ResourceResolver resolver = null;

        try {
            resolver = getResolver();

            Resource resource = resolver.getResource(path);

            if (resource != null) {

                ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

                if (map != null) {

                    map.put("changed", true);
                    resolver.commit();

                    log.info("Property 'changed=true' added at {}", path);
                }
            }

        } catch (Exception e) {
            log.error("Error updating property", e);
        } finally {
            if (resolver != null && resolver.isLive()) {
                resolver.close();
            }
        }
    }

    private ResourceResolver getResolver() throws LoginException {
        Map<String, Object> param = new HashMap<>();
        param.put(ResourceResolverFactory.SUBSERVICE, "yamunaTE");
        return resolverFactory.getServiceResourceResolver(param);
    }
}
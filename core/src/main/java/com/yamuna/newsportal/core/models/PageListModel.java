package com.yamuna.newsportal.core.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.ResourceResolver;

import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;

import com.adobe.cq.export.json.ComponentExporter;
import org.apache.sling.models.annotations.Exporter;

@Model(
    adaptables = SlingHttpServletRequest.class,
    adapters = { PageListModel.class, ComponentExporter.class },
    resourceType = "newsportal/components/page-list",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

@Exporter(
    name = "jackson",
    extensions = "json"
)
public class PageListModel {
    
     @ValueMapValue
    private String pagePath;

    @SlingObject
    private ResourceResolver resourceResolver;

    @SlingObject
    private SlingHttpServletRequest request;

    private List<String> pages = new ArrayList<>();

    public List<String> getPages() {
        return pages;
    }

    @PostConstruct
    protected void init() {

        try {
            String pageSizeParam = request.getParameter("pageSize");
            String pageLimitParam = request.getParameter("pageLimit");

            int pageSize = pageSizeParam != null ? Integer.parseInt(pageSizeParam) : 1;
            int pageLimit = pageLimitParam != null ? Integer.parseInt(pageLimitParam) : 3;

            int startIndex = (pageSize - 1) * pageLimit;
            int endIndex = startIndex + pageLimit;

            PageManager pageManager = resourceResolver.adaptTo(PageManager.class);
            Page parentPage = pageManager.getPage(pagePath);

            if (parentPage != null) {

                Iterator<Page> children = parentPage.listChildren();
                List<Page> childPages = new ArrayList<>();

                while (children.hasNext()) {
                    childPages.add(children.next());
                }

                for (int i = startIndex; i < endIndex && i < childPages.size(); i++) {
                    pages.add(childPages.get(i).getPath());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println("Page Path: " + pagePath);
        System.out.println("Pages Found: " + pages.size());
    }
}


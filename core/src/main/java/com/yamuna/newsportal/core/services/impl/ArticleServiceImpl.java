package com.yamuna.newsportal.core.services.impl;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.yamuna.newsportal.core.services.ArticleService;

@Component(immediate = true, 
           service = ArticleService.class, 
           enabled = true, 
           name = "Article Services OSGI Component")
public class ArticleServiceImpl implements ArticleService {
	
	private static final Logger LOG = LoggerFactory.getLogger(ArticleServiceImpl.class);
	
	@Activate
	public void activate() {
		LOG.info("Article Service Activate method is executed");
	}
	
	@Deactivate
	public void deactivate(){
		LOG.info("Article Service Deactivate method is executed");
	}
	
	@Modified
	public void update(){
		LOG.info("Article Service Update method is executed");
	}

	@Override
	public String getArticleMessage() {
		return "Article Title from Article OSGI Service";
	}
}

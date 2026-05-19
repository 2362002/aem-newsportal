package com.yamuna.newsportal.core.services;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate = true, enabled = true, name = "Press Release Services OSGI Component")
public class PressReleaseService {
	
		
		private static final Logger LOG = LoggerFactory.getLogger(PressReleaseService.class);
		
		@Reference
		ArticleService articleService;
		
		@Activate
		public void activate() {
			LOG.info("Press Release Service Activate method is executed");
			LOG.info("Message from Article Service {}",articleService.getArticleMessage());
		}
		
		@Deactivate
		public void deactivate(){
			LOG.info("Press Release Service Deactivate method is executed");
		}
		
		@Modified
		public void update(){
			LOG.info("Press Release Service Update method is executed");
		}

}

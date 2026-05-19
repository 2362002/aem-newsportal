package com.yamuna.newsportal.core.services.impl;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate = true, 
           enabled = true, 
           service = EloquaIntegrationServiceImpl.class)
@Designate(ocd = EloquaConfiguration.class)
public class EloquaIntegrationServiceImpl {
	
	private static final Logger LOG = LoggerFactory.getLogger(EloquaIntegrationServiceImpl.class);
	
	private String username;
	private long clientid;
	private long clientsecret;
	private String restapi;
	private boolean status;
	private String type;
	
	
	@Activate
	public void activate(EloquaConfiguration config) {
		LOG.info("Eloqua Integration Service Activate method is executed");
		updateConfiguration(config);
	}
	
	@Deactivate
	public void deactivate(EloquaConfiguration config){
		LOG.info("Eloqua Integration Service Deactivate method is executed");
	}
	
	@Modified
	public void update(EloquaConfiguration config){
		LOG.info("Eloqua Integration Service Update method is executed");
		updateConfiguration(config);
	}
	
	public void integration() {
		
	}
	
	public void updateConfiguration(EloquaConfiguration config) {
		this.username = config.username();
		this.clientid = config.clientid();
		this.clientsecret = config.clientsecret();
		this.restapi = config.restapi();
		this.status = config.status();
		this.type = config.type();
		LOG.info("Username {}, client id {}, client secret {}, rest api {}, status {}, type {}", 
			      username,clientid,clientsecret,restapi,status,type);
	}
}

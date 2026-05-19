package com.yamuna.newsportal.core.services.impl;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.osgi.service.metatype.annotations.Option;

@ObjectClassDefinition(description = "Eloqua Integration Seervice Configuration")
public @interface EloquaConfiguration {
	
	@AttributeDefinition(required = true, 
			             defaultValue = "newsportal-default",
			             name = "Username",
			             type = AttributeType.STRING,
			             description = "Username")
	public String username() default "newsportal";
	
	@AttributeDefinition(required = true, 
			             defaultValue = "623262",
			             name = "Client Id",
			             type = AttributeType.LONG,
			             description = "Client Id")
	public long clientid() default 623262326;
	
	@AttributeDefinition(required = true, 
			             defaultValue = "62323262323262",
			             name = "Client Secret",
			             type = AttributeType.LONG)
	public long clientsecret() default 62326232;
	
	@AttributeDefinition(required = true, 
			             defaultValue = "newsportal-default",
			             name = "Rest API",
			             type = AttributeType.STRING,
			             description = "Rest API")
	public String restapi() default "www.eloqua.com/api/forms/2";
	
	@AttributeDefinition(required = true, 
			             defaultValue = "false",
			             name = "Status",
			             type = AttributeType.BOOLEAN,
			             description = "Rest API")
	public boolean status() default true;
	
	@AttributeDefinition(required = true, 
                         options = {
                        		 @Option(label = "Direct", value = "direct"),
                        		 @Option(label = "API", value = "api"),
                        		 },
                         name = "Type",
                         type = AttributeType.STRING)
	public String type() default "direct";
	
}

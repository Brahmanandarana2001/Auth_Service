package com.bn.security;


import com.bn.additionalSecu.SpringApplicationContext;

public class SecurityConstants {

	public static final String HEADER_STING="Authorization";
	public static final String TOKEN_PREFIX="Bearer ";
	public static final String USER_ID="userId";
	
	public static String getTokenSecret() {
		AppProperties appProperties=(AppProperties)SpringApplicationContext.getBean("AppProperties");
		return appProperties.getTokenSecret();
	}
	/*
	 * Instead of hardcoding your JWT secret, you fetch it from AppProperties, which is most likely a @ConfigurationProperties bean that reads from application.properties.
    Uses SpringApplicationContext so it can call Spring beans from a static method (because static methods can’t use @Autowired).
	 */
	public static String getTokenExpirationTime() {
		AppProperties appProperties =(AppProperties)SpringApplicationContext.getBean("AppProperties");
		return appProperties.getTokenExpirationtime();
	}
}

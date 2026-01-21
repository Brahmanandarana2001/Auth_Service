package com.bn.additionalSecu;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class SpringApplicationContext implements ApplicationContextAware{

	private static ApplicationContext CONTEXT;//it extends from environment
	/**
	 * Return the unique id of this application context.
	 * @return the unique id of the context, or {@code null} if none
	 * This interface is a Spring callback that lets you capture the ApplicationContext when the application starts.
	Spring will automatically call the setApplicationContext() method and pass the context to you.
	 */
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		CONTEXT=applicationContext;
		
	}
	public static Object getBean(String beanName) {
		return CONTEXT.getBean(beanName);
	}
	
	public static <T>T getBean(Class<T> beanClass){
		return CONTEXT.getBean(beanClass);
	}

}

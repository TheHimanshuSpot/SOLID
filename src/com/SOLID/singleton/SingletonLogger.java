package com.SOLID.singleton;

import com.SOLID.core.Logger;

public class SingletonLogger implements Logger {
	
	private static SingletonLogger singletonLogger;
	private Logger logger;
	
	private SingletonLogger(Logger logger) {
		this.logger = logger;
	}
	
	public static synchronized SingletonLogger getInstance(Logger logger) {
		if(singletonLogger == null) {
			singletonLogger = new SingletonLogger(logger);
		}
		return singletonLogger;
	}

	@Override
	public void log(String message) {
		
		logger.log(message);
	}

}

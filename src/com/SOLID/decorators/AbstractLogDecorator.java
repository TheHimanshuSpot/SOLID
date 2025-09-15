package com.SOLID.decorators;

import com.SOLID.core.Logger;

public abstract class AbstractLogDecorator implements Logger {
	
	protected Logger wrappedLogger;

	@Override
	public void log(String message) {
		wrappedLogger.log(decorate(message));

	}
	
	abstract String decorate(String message);

}

package com.SOLID.decorators;

import java.time.LocalDate;

import com.SOLID.core.Logger;

public class TimestampDecorator extends AbstractLogDecorator {
	
	public TimestampDecorator(Logger logger) {
		wrappedLogger = logger;
	}

	@Override
	protected String decorate(String message) {
		// TODO Auto-generated method stub
		return LocalDate.now() + " " + message ;
	}

}

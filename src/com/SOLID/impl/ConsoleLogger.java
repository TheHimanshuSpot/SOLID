package com.SOLID.impl;

import com.SOLID.core.Logger;

public class ConsoleLogger implements Logger {

	@Override
	public void log(String message) {
		
		System.out.println(message);

	}

}

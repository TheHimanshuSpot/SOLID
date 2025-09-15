package com.SOLID.decorators;

import java.net.InetAddress;
import java.net.UnknownHostException;

import com.SOLID.core.Logger;

public class HostNameDecorator extends AbstractLogDecorator{
	
	
	public HostNameDecorator(Logger logger) {
		wrappedLogger = logger;
	}
	
	@Override
	protected String decorate(String message) {
		
		try {
			String hostName = InetAddress.getLocalHost().getHostName();
			return hostName + " "+message;
		}catch(UnknownHostException e) {
			return "Unknown Host " + message;
		}
	}

}

package com.SOLID.demo;


import com.SOLID.core.Logger;
import com.SOLID.decorators.HostNameDecorator;
import com.SOLID.decorators.TimestampDecorator;
import com.SOLID.impl.NetworkLogger;
import com.SOLID.singleton.SingletonLogger;

public class NetworkLoggerDemo {
	
	
	public static void main(String...strings ) {
		int port = 12345;
		String hostName = "localhost";
		NetworkLogger networkLogger = new NetworkLogger(hostName, port);
		HostNameDecorator hostNameDecorator = new HostNameDecorator(networkLogger);
		TimestampDecorator timestampDecorator = new TimestampDecorator(hostNameDecorator);
		Logger logger =  SingletonLogger.getInstance(timestampDecorator);
		int messageCount = 5;
		
		for(int i = 0;i<messageCount;i++) {
			String message = String.format("logging message %03d ", i+1);
			logger.log(message);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.println("Interrupted while waiting to send next message "+e.getMessage());
				Thread.currentThread().interrupt();
				break;
			}

		}
		
		
	}

}

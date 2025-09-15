package com.SOLID.server;

import java.io.IOException;

import com.SOLID.core.Logger;
import com.SOLID.impl.FileLogger;
import com.SOLID.singleton.SingletonLogger;

public class ServerMain {
	
	public static void main(String...strings ) {
		int port =12345;
		String fileName = "server_logs.log";
	
		try {
			FileLogger fileLogger = new FileLogger(fileName);
			SingletonLogger singletonLogger = SingletonLogger.getInstance(fileLogger);
			LoggingServer loggingServer = new LoggingServer(port, singletonLogger);
			System.out.println("starting server at port: "+port);
			loggingServer.startServer();
			
			System.out.println("logging server has been stopped");
			
			
			
			
			
			
			
		} catch (IOException e) {
			System.out.println("An error occurred to read/write the file: "+fileName+ " "+e.getMessage());
			System.exit(0);
		}
		
	}

}

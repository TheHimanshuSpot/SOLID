package com.SOLID.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

import com.SOLID.core.Logger;

public class LoggingServer {
	private Logger logger;
	private int port;
	private boolean isRunning;
	public LoggingServer(int port, Logger logger) {
		this.logger = logger;
		this.port = port;
		isRunning = true;
		
	}
	
	public void startServer() {
		
		try(ServerSocket serverSocket = new ServerSocket(port)){
			System.out.println("server is running on port: "+this.port);
			
			while(isRunning) {
			Socket socket = serverSocket.accept();
					BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			String messageLine;
			while((messageLine = reader.readLine())!=null && isRunning == true) {
				logger.log(messageLine);
			}
			}
			
			
		}catch(Exception e) {
			System.err.println("An error occurred while initializing the socket");
		}
		
	}
	
	

}

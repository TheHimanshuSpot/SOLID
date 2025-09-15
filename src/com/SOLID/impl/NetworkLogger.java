package com.SOLID.impl;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.net.Socket;

import com.SOLID.core.Logger;

public class NetworkLogger implements Logger {
	
	private String hostName;
	private int port;
	
	public NetworkLogger(String hostName, int port){
		this.hostName = hostName;
		this.port = port;
	}

	@Override
	public void log(String message) {
		
		try(Socket socket = new Socket(hostName, port);
				BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))	){
			
			writer.write(message);
			writer.newLine();
			writer.flush();
			
		}catch(Exception e) {
			System.out.println("Failed to send log message: "+getClass().getSimpleName()+" "+e.getMessage());
			
		}

	}
	
	

}

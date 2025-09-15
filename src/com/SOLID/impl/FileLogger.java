package com.SOLID.impl;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import com.SOLID.core.Logger;


public class FileLogger implements Logger{
	
	PrintWriter writer;
	
	public FileLogger(String fileName) throws IOException{
		writer = new PrintWriter(new FileWriter(fileName, true));
	}

	@Override
	public void log(String message) {
		writer.println(message);
		writer.flush();
		
	}

}

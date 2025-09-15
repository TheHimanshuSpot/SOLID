	package SingleDesignPattern;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.time.LocalDate;

public class BasicLoggerRunner {
	
	
	public static void main (String...strings ) throws IOException, InterruptedException {
		
		BasicLogger basiclogger = new BasicLogger("health.txt");
		basiclogger.log("weight = 45kg");
		
		BasicSingletonLogger basicSingletonlogger = BasicSingletonLogger.getInstance("health.txt");
		basicSingletonlogger.log("Height = 5.5ft");
		
	}
	
	

}

class BasicLogger{
		
	private static PrintWriter printWriter;
	
	public BasicLogger(String fileName) throws IOException{
		
		
			
			printWriter = new PrintWriter(new FileWriter(fileName,true));
		
	}
	
	public void log(String message) {
		
		printWriter.println(decorate(message));
		printWriter.flush();
		
		
	}
	
	private String decorate(String message) {
		String computerName;
		LocalDate now = LocalDate.now();
		try {
			computerName = InetAddress.getLocalHost().getHostName();
			return String.format("[%s] [%s] %s", computerName, now, message);
		}catch(IOException e) {
			return String.format("[unknown host] [%s] %s", now, message);
		}
	}
	
	
	
	
	
}


class BasicSingletonLogger{
	private static BasicSingletonLogger basicSingletonLogger;
	private PrintWriter printWriter;
	
	private BasicSingletonLogger(String fileName) throws IOException{
		
		
			
			printWriter = new PrintWriter(new FileWriter(fileName,true));
		
	}
	
	public static synchronized BasicSingletonLogger getInstance(String fileName) {
		try {
		if(basicSingletonLogger ==null) {
			basicSingletonLogger = new BasicSingletonLogger(fileName);
		}
		}catch(IOException e) {
			throw new RuntimeException("Failed to initialized Logger");
		}
		return basicSingletonLogger;
		
	}
	
	
	public void log(String message) {
		
		printWriter.println(decorate(message));
		printWriter.flush();
		
		
	}
	
	private String decorate(String message) {
		String computerName;
		LocalDate now = LocalDate.now();
		try {
			computerName = InetAddress.getLocalHost().getHostName();
			return String.format("[%s] [%s] %s", computerName, now, message);
		}catch(IOException e) {
			return String.format("[unknown host] [%s] %s", now, message);
		}
	}
	
	
	
	
	
}
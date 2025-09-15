package SingleDesignPattern;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDate;

public class ImprovedLoggerRunner {
	
	public static void main(String...strings ) {
		SingletonLoggerDI singletonLogger = SingletonLoggerDI.getInstance("health.txt");
		
		singletonLogger.log("This is via improvedLogger. Height = 5.5ft");
	}

}

abstract class AbstractLogger{
	
	protected PrintWriter writer;
	
	public void log(String message) {
		
		String decoratedMessage = decoratedMessage(message);
		writer.println(decoratedMessage);
		writer.flush();
	}
	
	protected String decoratedMessage(String message) {
		
		String computerName;
		try {
			computerName = InetAddress.getLocalHost().getHostName();
			return String.format("[%s] [%s] %s",computerName, LocalDate.now(),message );
		}catch(UnknownHostException e) {
			return String.format("[Unknown host] [%s] %s", LocalDate.now(), message);
		}
	}
}

class SingletonLoggerDI extends AbstractLogger{
	
	private static SingletonLoggerDI instance;
	
	private SingletonLoggerDI(String fileName) throws IOException{
		writer = new PrintWriter(new FileWriter(fileName,true));
	}
	
	public static SingletonLoggerDI getInstance(String fileName) {
		
		if(instance == null) {
			
			try{
				instance = new SingletonLoggerDI(fileName);
			}catch(IOException e){
				throw new RuntimeException("Logger not initialized");
			}
		}
		
		return instance;
	}
	
	
	
	
	
	
}






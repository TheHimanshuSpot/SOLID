package SingleDesignPattern;

import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDate;

public class Test {
	
	public static void main(String ...strings ) {
		Logger logger = new ConsoleLogger();
		TimestampLogDecorator timestampLogDecorator = new TimestampLogDecorator(logger);
		HostNameLogDecorator hostNameLogDecorator = new HostNameLogDecorator(timestampLogDecorator);
		ClassNameLogDecorator classNameLogDecorator = new ClassNameLogDecorator(hostNameLogDecorator);
		classNameLogDecorator.log("this is line number 14");
	}

}

interface Logger{
	void log(String message);
}
abstract class AbstractLogDecorator implements Logger{
	protected Logger logger;
	@Override
	public void log(String message) {
		String decoratedMessage = decorate(message);
		logger.log(decoratedMessage);
	}
	
	abstract protected String decorate(String message);
}
class ConsoleLogger implements Logger{
	PrintWriter writer = new PrintWriter(System.out);
	public void log(String message) {
		writer.println(message);
		writer.flush();
	}
}

class TimestampLogDecorator extends AbstractLogDecorator{
	
	public TimestampLogDecorator(Logger logger) {
		this.logger = logger;
	}
	
	protected String decorate(String message) {
		return LocalDate.now() +  " " + message;
	}
	
}

class HostNameLogDecorator extends AbstractLogDecorator{
	
	public HostNameLogDecorator(Logger logger) {
		this.logger = logger;
	}
	protected String decorate(String message) {
		try {
			String hostName = InetAddress.getLocalHost().getHostName();
			return hostName + " " + message;
		}catch(UnknownHostException e) {
			return "Unknown Host " + message;
		}
	}
}

class ClassNameLogDecorator extends AbstractLogDecorator{
	public ClassNameLogDecorator(Logger logger) {
		this.logger = logger;
	}
	
	@Override
	protected String decorate(String message) {
		return this.getClass().getSimpleName() +" " + message;
	}
}
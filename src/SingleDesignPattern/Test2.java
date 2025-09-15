package SingleDesignPattern;

public class Test2 {
	
	public static void main(String...strings ) {
		
		
		
		
		for(int i = 0;i<100;i++) {
			System.out.println("this is test 2 " + i);
			try {
				Thread.currentThread().sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

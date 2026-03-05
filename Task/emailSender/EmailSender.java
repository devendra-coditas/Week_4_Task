package week4.Task.emailSender;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EmailSender {
	static long platformTime;
	static long virtualTime;
	public void display() {
		EmailService service=new EmailService();
		sendByPlatformThread(service);
		sendByVirtualThread(service);
		System.out.println("Platform Thread Time: "+platformTime+" ms" );
		System.out.println("Virtual Thread Time: "+virtualTime+" ms" );
		
	}
	
	static void sendByPlatformThread(EmailService service)
	{
		long start=System.currentTimeMillis();
		try(ExecutorService executor= Executors.newFixedThreadPool(100)) {
			for (int i = 1; i <=10000; i++) {
				Email email=new Email(i,"Welcome user");
				executor.execute(()->service.sendEmail(email));
			}
			
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}
		long end=System.currentTimeMillis();
//		System.out.println("Platform Thread Time: "+(end-start)+" ms" );
		platformTime=end-start;
	}
	static void sendByVirtualThread(EmailService service)
	{
		long start=System.currentTimeMillis();
		try(ExecutorService executor= Executors.newVirtualThreadPerTaskExecutor()) {
			for (int i = 1; i <=10000; i++) {
				Email email=new Email(i,"Welcome user");
				executor.execute(()->service.sendEmail(email));
			}
			
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}
		long end=System.currentTimeMillis();
//		System.out.println("Virtual Thread Time: "+(end-start)+" ms" );
		virtualTime=end-start;
	}

}

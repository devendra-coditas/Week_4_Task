package week4.Task.emailSender;

public class EmailService {
	public void sendEmail(Email email) {
		try {
			Thread.sleep(1000);
			System.out.println("Email sent to user" + email.userid());
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}
	}
}

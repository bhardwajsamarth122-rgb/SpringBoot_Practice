package in.samarth.dummycCheck;

public class emailService implements notificationService {
    @Override
    public void sendNotification() {
        System.out.println("email sent successfully");
    }

}

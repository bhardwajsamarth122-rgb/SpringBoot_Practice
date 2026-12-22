package in.samarth;

import in.samarth.dummycCheck.emailService;
import in.samarth.dummycCheck.notificationService;
import in.samarth.dummycCheck.popUpNotification;

public class orderService {


    notificationService notification;
    // we have to choose the notification out of the implementation of notificationService interface

    public orderService(notificationService notification) {
        this.notification = notification;
    }

    public orderService() {

    }

    public void setNotification(notificationService notification) {
        this.notification = notification;
    }

    public void placeOrder(){
        System.out.println("order placed");
        notification.sendNotification();
    }
}

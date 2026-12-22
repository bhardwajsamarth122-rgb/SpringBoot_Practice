package in.samarth;
import in.samarth.dummycCheck.emailService;
import in.samarth.dummycCheck.notificationService;
import in.samarth.dummycCheck.popUpNotification;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        notificationService notification1 = new emailService();
        notificationService notification2 = new popUpNotification();

        orderService order = new orderService(notification1);

        // Possible only because of the default constructor is available in the orderService class
        orderService order1 = new orderService();
        order1.setNotification(notification2); // for default constructor i also have the setter function in orderService

        // order calls

        order.placeOrder();
        System.out.println();
        order1.placeOrder();

        }
    }

package in.learning.ProfileDemoApplication.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"prod", "default", "staging"})
public class NotificationGeneral implements NotificationService{
    @Override
    public String send() {
        return "General Notification sent";
    }
}

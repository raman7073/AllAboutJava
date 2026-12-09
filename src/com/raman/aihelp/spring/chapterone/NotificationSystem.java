
package com.raman.aihelp.foundation.noticationsystem;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

interface NotificationSender {
    void send(String message);
}

class EmailSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class WhatsAppSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("WhatsApp: " + message);
    }
}

//class NotificationService {
//
//    private final NotificationSender sender;
//
//    public NotificationService(NotificationSender sender) {
//        this.sender = Objects.requireNonNull(sender);
//    }
//
//    public void notifyUser(String message) {
//        sender.send(message);
//    }
//}

//class NotificationService {
//
//    private final NotificationSender emailSender;
//    private final NotificationSender smsSender;
//    private final NotificationSender whatsAppSender;
//
//    public NotificationService(
//            NotificationSender emailSender,
//            NotificationSender smsSender,
//            NotificationSender whatsAppSender) {
//
//        this.emailSender = emailSender;
//        this.smsSender = smsSender;
//        this.whatsAppSender = whatsAppSender;
//    }
//
//    public void notifyUser(String channel, String message) {
//
//        if ("EMAIL".equals(channel)) {
//            emailSender.send(message);
//        } else if ("SMS".equals(channel)) {
//            smsSender.send(message);
//        } else if ("WHATSAPP".equals(channel)) {
//            whatsAppSender.send(message);
//        } else {
//            throw new IllegalArgumentException("Invalid channel");
//        }
//    }
//}

// High-level business logic
class NotificationService {

    private final Map<String, NotificationSender> senders;

    // Constructor dependency injection
    public NotificationService(
            Map<String, NotificationSender> senders) {

        this.senders = Map.copyOf(senders);
    }

    public void notifyUser(String channel, String message) {

        // Retrieve the appropriate implementation
        NotificationSender sender = senders.get(channel);

        // Validate the channel
        if (sender == null) {
            throw new IllegalArgumentException(
                    "Unsupported channel: " + channel
            );
        }

        // Delegate responsibility
        sender.send(message);
    }
}

public class NotificationSystem {

    public static void main(String[] args) {

//        NotificationSender sender = new EmailSender();
//
//        NotificationService service =
//                new NotificationService(sender);
//
//        service.notifyUser("Implementing thing to understand");
//
//        NotificationSender sender1 = new SmsSender();
//
//        NotificationService service1 =
//                new NotificationService(sender1);
//
//        service1.notifyUser("Build Understanding");
//
//        NotificationService service2 =
//                new NotificationService(new WhatsAppSender());
//
//        service2.notifyUser("Learning Spring");

//        NotificationService service = new NotificationService(
//                new EmailSender(),
//                new SmsSender(),
//                new WhatsAppSender()
//        );
//
//        service.notifyUser("EMAIL", "Welcome");
//        service.notifyUser("SMS", "Your OTP");
//        service.notifyUser("WHATSAPP", "Order confirmed");


        // Create and register dependencies
        Map<String, NotificationSender> senders =
                new HashMap<>();

        senders.put("EMAIL", new EmailSender());
        senders.put("SMS", new SmsSender());
        senders.put("WHATSAPP", new WhatsAppSender());

        // Inject all dependencies
        NotificationService service =
                new NotificationService(senders);

        // Runtime strategy selection
        service.notifyUser("EMAIL", "Welcome Raman");
        service.notifyUser("SMS", "Your OTP is 1234");
        service.notifyUser("WHATSAPP", "Order confirmed");

        // Test unsupported channel
        try {
            service.notifyUser("UNKNOWN", "Hello");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}


package com.kifiukvasyl.BLL.Services;

import com.kifiukvasyl.model.EmailRequest;
import com.kifiukvasyl.model.EnrollmentEvent;
import com.kifiukvasyl.model.Notification;
import com.kifiukvasyl.model.User;
import io.smallrye.common.annotation.Blocking;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Outgoing;

public class EnrollmentConsumer {
    @Incoming("enrollments-in")
    @Outgoing("emails-out")
    @Blocking
    @Transactional
    public EmailRequest process(EnrollmentEvent event) {


        System.out.println("KAFKA: Отримано повідомлення про запис користувача " + event.userId);


        String message = "Вітаємо ви успішно записалися на курс: " + event.courseTitle;
        Notification.add(event.userId, message);

        System.out.println("Повідомлення збережено в БД для користувача " + event.userId);

        User user = User.findById(event.userId);
        String userEmail = user.email;

        EmailRequest emailRequest = new EmailRequest(
                userEmail,
                "Успішний запис на курс",
                message
        );

        return emailRequest;
    }
}

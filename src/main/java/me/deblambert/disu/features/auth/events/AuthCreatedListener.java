package me.deblambert.disu.features.auth.events;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.common.utils.mail.MailUtils;
import me.deblambert.disu.features.auth.events.dto.AuthCreatedEvent;
import org.springframework.mail.MailSendException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class AuthCreatedListener {

    private final MailUtils mailUtils;

    @Async
    @TransactionalEventListener
    public void handleAuthCreatedEvent(AuthCreatedEvent event) throws InterruptedException {
        int attempts = 0;
        boolean sent = false;
        while (!sent && attempts < 5) {
            try {
                mailUtils.sendOtpConfirmation(event.email(), event.username(), event.OTP());
                sent = true;
            } catch (MailSendException e) {
                attempts++;
                System.out.println("Échec envoi OTP, tentative {}" + attempts + e);
                Thread.sleep(5000);
            }
        }
        if (!sent) {
            System.out.println("Impossible d'envoyer l'OTP pour l'utilisateur {}" + event.userId());
        }
    }

}

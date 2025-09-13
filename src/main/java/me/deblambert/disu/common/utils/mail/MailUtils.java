package me.deblambert.disu.common.utils.mail;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MailUtils {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String from;

    @Async
    public void sendOtpConfirmation(String to, String username, Integer otp) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setTo(to);
            message.setSubject("Confirm your registration");
            message.setText(
                    "Hello " + username + ",\n\n" +
                            "Thank you for registering! Your OTP code is: " + otp + "\n\n" +
                            "This code will expire in 8 minutes.\n\n" +
                            "Best regards,\n" +
                            "The Tchora Team"
            );

            this.javaMailSender.send(message);
            System.out.println("OTP email sent successfully to " + to);

        } catch (Exception e) {
            // Log l'erreur
            System.err.println("Failed to send OTP email to " + to);
        }
    }
}

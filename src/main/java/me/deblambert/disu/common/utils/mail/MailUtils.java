package me.deblambert.disu.common.utils.mail;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MailUtils {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String from;

    @Value("${app.frontend.base-url}")
    private String frontendBaseUrl;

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

    @Async
    public void sendWorkspaceInvitation(String to, String username, String workspaceName) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");

            helper.setFrom(from);
            helper.setTo(to);
            helper.setReplyTo(from);
            helper.setSubject("You have been added to a workspace");

            String content = """
                <p>Hello <strong>%s</strong>,</p>
                <p>You have been added to the workspace: <strong>%s</strong>.</p>
                <p>You can now log in and start collaborating with your team.</p>
                <br/>
                <p>Best regards,<br/>The Tchora Team</p>
                """.formatted(username, workspaceName);

            helper.setText(content, true);

            javaMailSender.send(mimeMessage);
            System.out.println("✅ Invitation email sent to {} for workspace {}" + to + workspaceName);

        } catch (Exception e) {
            System.out.println("❌ Failed to send workspace invitation email to {}" + to + e);
        }
    }

    @Async
    public void sendWorkspaceInvitationEmail(String to, String username, String workspaceName, Long invitationId) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");

            helper.setFrom(from);
            helper.setTo(to);
            helper.setReplyTo(from);
            helper.setSubject("You have been invited to join a workspace");

            String content = getString(username, workspaceName, invitationId);

            helper.setText(content, true);

            javaMailSender.send(mimeMessage);
            System.out.printf("✅ Invitation email sent to %s for workspace %s%n", to, workspaceName);

        } catch (Exception e) {
            System.out.printf("❌ Failed to send workspace invitation email to %s: %s%n", to, e.getMessage());
        }
    }

    private String getString(String username, String workspaceName, Long invitationId) {
        String acceptUrl = frontendBaseUrl + "/invitations/accept?invitationId=" + invitationId;
        String declineUrl = frontendBaseUrl + "/invitations/decline?invitationId=" + invitationId;

        String content = """
        <p>Hello <strong>%s</strong>,</p>
        <p>You have been invited to join the workspace: <strong>%s</strong>.</p>
        <p>Please click below to accept or decline this invitation:</p>
        <p>
            <a href="%s" style="padding:10px 15px; background:#4CAF50; color:#fff; text-decoration:none; border-radius:5px;">Accept Invitation</a>
            &nbsp;
            <a href="%s" style="padding:10px 15px; background:#f44336; color:#fff; text-decoration:none; border-radius:5px;">Decline Invitation</a>
        </p>
        <br/>
        <p>Best regards,<br/>The Tchora Team</p>
        """.formatted(username, workspaceName, acceptUrl, declineUrl);
        return content;
    }


}

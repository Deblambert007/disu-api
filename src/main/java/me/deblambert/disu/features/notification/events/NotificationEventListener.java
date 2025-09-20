package me.deblambert.disu.features.notification.events;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.notification.domain.entities.NotificationEntity;
import me.deblambert.disu.features.notification.events.dto.InvitationAcceptedEvent;
import me.deblambert.disu.features.notification.publisher.NotificationPublisher;
import me.deblambert.disu.features.notification.repository.NotificationRepository;
import me.deblambert.disu.features.user.repository.UserRepository;
import me.deblambert.disu.features.workspace.repositories.WorkspaceMemberRepository;
import me.deblambert.disu.features.workspace.repositories.WorkspaceRepository;
import org.antlr.v4.runtime.misc.LogManager;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationEventListener {

    private final NotificationRepository notificationRepository;
    private final NotificationPublisher notificationPublisher;
    private final WorkspaceRepository workspaceRepository;
    private final UserRepository userRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;

    @EventListener
    public void handleInvitationAccepted(InvitationAcceptedEvent event) {
        // Récupérer les entités depuis les IDs
        var workspace = workspaceRepository.findById(event.workspaceId())
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found"));

        var newUser = userRepository.findById(event.newMemberId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        // 1️⃣ Notification de bienvenue pour le nouvel utilisateur
        var welcomeNotif = NotificationEntity.builder()
                .user(newUser)
                .type("WELCOME")
                .message("Bienvenue dans le workspace " + workspace.getName() + " 🎉")
                .build();
        notificationRepository.save(welcomeNotif);
        notificationPublisher.publish(newUser.getId(), welcomeNotif);

        // 2️⃣ Notifications pour les autres membres
        var members = workspaceMemberRepository.findAllByWorkspaceId(workspace.getId());
        for (var member : members) {
            if (!member.getMember().getId().equals(newUser.getId())) {
                var memberNotif = NotificationEntity.builder()
                        .user(member.getMember())
                        .type("NEW_MEMBER")
                        .message(newUser.getUsername() + " a rejoint le workspace " + workspace.getName())
                        .build();
                notificationRepository.save(memberNotif);
                notificationPublisher.publish(member.getMember().getId(), memberNotif);
            }
        }
    }


}

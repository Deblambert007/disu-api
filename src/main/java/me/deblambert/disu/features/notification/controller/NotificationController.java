package me.deblambert.disu.features.notification.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.config.security.auth.entity.CustomUserDetail;
import me.deblambert.disu.features.notification.NotificationService;
import me.deblambert.disu.features.notification.domain.dto.response.NotificationResponse;
import me.deblambert.disu.features.notification.domain.mapper.NotificationMapper;
import me.deblambert.disu.features.notification.publisher.NotificationPublisher;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationPublisher notificationPublisher;
    private final NotificationMapper notificationMapper;
    private final NotificationService notificationService;

    @SubscriptionMapping("notificationReceived")
    public Flux<NotificationResponse> notificationReceived(@AuthenticationPrincipal CustomUserDetail currentUser) {
        return notificationPublisher.getPublisherForUser(currentUser.user().getId())
                .map(notificationMapper::toDto);
    }

    @QueryMapping
    public List<NotificationResponse> readNotifications(@AuthenticationPrincipal CustomUserDetail currentUser) {
        return this.notificationService.readNotifications(currentUser.user().getId());
    }

    @QueryMapping
    public List<NotificationResponse> unreadNotifications(@AuthenticationPrincipal CustomUserDetail currentUser) {
        return this.notificationService.unreadNotifications(currentUser.user().getId());
    }

    @MutationMapping
    public NotificationResponse markNotificationAsRead(@Argument Long notificationId, @AuthenticationPrincipal CustomUserDetail currentUser) {
        return this.notificationService.markNotificationAsRead(notificationId, currentUser.user().getId());
    }

    @MutationMapping
    public List<NotificationResponse> markAllNotificationsAsRead(@AuthenticationPrincipal CustomUserDetail currentUser) {
        return this.notificationService.markAllNotificationsAsRead(currentUser.user().getId());
    }

}

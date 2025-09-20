package me.deblambert.disu.features.notification.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.config.security.auth.entity.CustomUserDetail;
import me.deblambert.disu.features.notification.domain.dto.response.NotificationResponse;
import me.deblambert.disu.features.notification.domain.mapper.NotificationMapper;
import me.deblambert.disu.features.notification.publisher.NotificationPublisher;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

@Controller
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationPublisher notificationPublisher;
    private final NotificationMapper notificationMapper;

    @SubscriptionMapping("notificationReceived")
    public Flux<NotificationResponse> notificationReceived(@AuthenticationPrincipal CustomUserDetail currentUser) {
        return notificationPublisher.getPublisherForUser(currentUser.user().getId())
                .map(notificationMapper::toDto);
    }

}

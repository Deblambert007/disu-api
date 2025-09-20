package me.deblambert.disu.features.notification.publisher;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.notification.domain.entities.NotificationEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class NotificationPublisher {

    // Flux pour chaque utilisateur
    private final Map<Long, Sinks.Many<NotificationEntity>> userSinks = new ConcurrentHashMap<>();

    // Retourne le Flux auquel le resolver GraphQL va s'abonner
    public Flux<NotificationEntity> getPublisherForUser(Long userId) {
        return userSinks
                .computeIfAbsent(userId, id -> Sinks.many().multicast().onBackpressureBuffer())
                .asFlux();
    }

    // Pousser une notification vers un utilisateur précis
    public void publish(Long userId, NotificationEntity notification) {
        userSinks
                .computeIfAbsent(userId, id -> Sinks.many().multicast().onBackpressureBuffer())
                .tryEmitNext(notification);
    }

}

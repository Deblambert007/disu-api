package me.deblambert.disu.features.notification.repository;

import me.deblambert.disu.features.notification.domain.entities.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {
}

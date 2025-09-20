package me.deblambert.disu.features.notification.repository;

import me.deblambert.disu.features.notification.domain.entities.NotificationEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {

    @EntityGraph(attributePaths = {"user", "user.profile"})
    List<NotificationEntity> findAllByUser_IdAndReadIsFalse(Long userId);

    @EntityGraph(attributePaths = {"user", "user.profile"})
    Optional<NotificationEntity> findByIdAndUser_Id(Long notificationId, Long userId);

    @EntityGraph(attributePaths = {"user", "user.profile"})
    List<NotificationEntity> findAllByUser_IdAndReadIsTrue(Long ownerId);
}


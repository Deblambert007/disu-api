package me.deblambert.disu.features.notification;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.notification.domain.dto.response.NotificationResponse;
import me.deblambert.disu.features.notification.domain.entities.NotificationEntity;
import me.deblambert.disu.features.notification.domain.mapper.NotificationMapper;
import me.deblambert.disu.features.notification.repository.NotificationRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationMapper notificationMapper;
    private final NotificationRepository notificationRepository;

    @Transactional
    public List<NotificationResponse> readNotifications(Long ownerId) {
        List<NotificationEntity> notifications = notificationRepository.findAllByUser_IdAndReadIsTrue(ownerId);
        return notifications.stream()
                .map(notificationMapper::toDto)
                .toList();
    }

    @Transactional
    public List<NotificationResponse> unreadNotifications(Long ownerId) {
        List<NotificationEntity> notifications = notificationRepository.findAllByUser_IdAndReadIsFalse(ownerId);
        return notifications.stream()
                .map(notificationMapper::toDto)
                .toList();
    }

    @Transactional
    public NotificationResponse markNotificationAsRead(Long notificationId, Long userId) {
        NotificationEntity notification = notificationRepository.findByIdAndUser_Id(notificationId, userId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));
        notification.setRead(true);
        return notificationMapper.toDto(notification);
    }

    @Transactional
    public List<NotificationResponse> markAllNotificationsAsRead(Long userId) {
        List<NotificationEntity> unread = notificationRepository.findAllByUser_IdAndReadIsFalse(userId);
        unread.forEach(n -> {
            n.setRead(true);
        });
        return unread.stream()
                .map(notificationMapper::toDto)
                .toList();
    }


}

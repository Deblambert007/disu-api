package me.deblambert.disu.features.notification.domain.mapper;

import me.deblambert.disu.features.notification.domain.dto.response.NotificationResponse;
import me.deblambert.disu.features.notification.domain.entities.NotificationEntity;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponse toDto(NotificationEntity entity) {
        if (entity == null) return null;

        return NotificationResponse.builder()
                .id(entity.getId())
                .type(entity.getType())
                .message(entity.getMessage())
                .read(entity.isRead())
                .createdAt(entity.getCreatedAt())
                .build();

    }

}

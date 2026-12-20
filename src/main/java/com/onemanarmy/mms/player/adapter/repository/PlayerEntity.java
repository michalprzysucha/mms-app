package com.onemanarmy.mms.player.adapter.repository;

import com.onemanarmy.mms.player.domain.Player;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor
@Getter
@Builder
class PlayerEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @NotNull
    private Long discordId;

    @NotBlank
    private String name;

    @CreatedDate
    OffsetDateTime createdAt;

    @LastModifiedDate
    OffsetDateTime updatedAt;

    static PlayerEntity from(Player player) {
        return PlayerEntity.builder()
                .id(player.id())
                .discordId(player.discordId())
                .name(player.name())
                .build();
    }
}

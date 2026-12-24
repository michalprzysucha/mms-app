package com.onemanarmy.mms.player.adapter.repository;

import com.onemanarmy.mms.player.domain.Player;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "player")
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor
@Getter
@Builder
class PlayerEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @OneToOne
    @JoinColumn(name = "player_statistics_id", referencedColumnName = "id")
    private PlayerStatisticsEntity statistics;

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
                .statistics(PlayerStatisticsEntity.fromDomain(player.statistics()))
                .build();
    }

    public Player toDomain() {
        return Player.builder()
                .id(id)
                .discordId(discordId)
                .name(name)
                .build();
    }
}

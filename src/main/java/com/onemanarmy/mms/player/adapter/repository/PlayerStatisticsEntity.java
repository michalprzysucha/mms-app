package com.onemanarmy.mms.player.adapter.repository;

import com.onemanarmy.mms.player.domain.PlayerStatistics;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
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
@Getter
@Table(name = "player_statistics")
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor
class PlayerStatisticsEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Min(0)
    private int victoriesCount;

    @Min(0)
    private int lossesCount;

    @Min(1000)
    private int rating;

    private int mmr;

    @CreatedDate
    private OffsetDateTime createdAt;

    @LastModifiedDate
    private OffsetDateTime updatedAt;

    static PlayerStatisticsEntity fromDomain(PlayerStatistics playerStatistics) {
        return PlayerStatisticsEntity.builder()
                .id(playerStatistics.id())
                .victoriesCount(playerStatistics.victoriesCount())
                .lossesCount(playerStatistics.lossesCount())
                .rating(playerStatistics.rating())
                .mmr(playerStatistics.mmr())
                .build();
    }

    PlayerStatistics toDomain() {
        return PlayerStatistics.builder()
                .id(id)
                .victoriesCount(victoriesCount)
                .lossesCount(lossesCount)
                .rating(rating)
                .mmr(mmr)
                .build();
    }
}

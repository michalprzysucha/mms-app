package com.onemanarmy.mms.player.adapter.repository;

import com.onemanarmy.mms.player.domain.PlayerStatistics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PlayerStatisticsRepositoryAdapter {

    private final PlayerStatisticsJpaRepository playerStatisticsJpaRepository;

    public PlayerStatistics save(PlayerStatistics playerStatistics) {
        return playerStatisticsJpaRepository.save(PlayerStatisticsEntity.fromDomain(playerStatistics)).toDomain();
    }
}

package com.onemanarmy.mms.player;

import com.onemanarmy.mms.player.adapter.repository.PlayerRepositoryAdapter;
import com.onemanarmy.mms.player.adapter.repository.PlayerStatisticsRepositoryAdapter;
import com.onemanarmy.mms.player.domain.Player;
import com.onemanarmy.mms.player.domain.PlayerStatistics;
import com.onemanarmy.mms.player.dto.AddPlayerCommand;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
class PlayerService {

    private static final int INITIAL_RATING = 1000;
    private static final int INITIAL_MMR = 1000;
    private static final int INITIAL_VICTORIES_COUNT = 0;
    private static final int INITIAL_LOSSES_COUNT = 0;

    private final PlayerRepositoryAdapter playerRepositoryAdapter;
    private final PlayerStatisticsRepositoryAdapter playerStatisticsRepositoryAdapter;

    @Transactional
    void addPlayer(AddPlayerCommand command) {
        log.info("Adding new player with name: {} and discord ID: {}", command.name(), command.discordId());

        PlayerStatistics newStatistics = createPlayerStatistics();
        Player newPlayer = prepareNewPlayer(command.name(), command.discordId(), newStatistics);
        UUID playerId = playerRepositoryAdapter.save(newPlayer).id();
    }

    private Player prepareNewPlayer(String name, Long discordId, PlayerStatistics statistics) {
        return Player.builder()
                .name(name)
                .discordId(discordId)
                .statistics(statistics)
                .build();
    }

    private PlayerStatistics createPlayerStatistics() {
        var newStatistics = PlayerStatistics.builder()
                .victoriesCount(INITIAL_VICTORIES_COUNT)
                .lossesCount(INITIAL_LOSSES_COUNT)
                .rating(INITIAL_RATING)
                .mmr(INITIAL_MMR)
                .build();

        return playerStatisticsRepositoryAdapter.save(newStatistics);
    }
}

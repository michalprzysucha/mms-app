package com.onemanarmy.mms.player

import com.onemanarmy.mms.IntegrationTestBase
import com.onemanarmy.mms.player.adapter.repository.PlayerStatisticsTestDataRepositoryAdapter
import com.onemanarmy.mms.player.adapter.repository.PlayerTestDataRepositoryAdapter
import com.onemanarmy.mms.player.dto.AddPlayerCommand
import org.springframework.beans.factory.annotation.Autowired

class AddPlayerIntegrationTest extends IntegrationTestBase {

    @Autowired
    PlayerService playerService

    @Autowired
    PlayerTestDataRepositoryAdapter playerTestDataRepositoryAdapter

    @Autowired
    PlayerStatisticsTestDataRepositoryAdapter playerStatisticsTestDataRepositoryAdapter

    def "should save player in DB"() {
        given:
        def command = new AddPlayerCommand("Alpha", 123456789L)

        when:
        playerService.addPlayer(command)

        then:
        def allPlayers = playerTestDataRepositoryAdapter.findAllPlayers()
        def persistedPlayer = allPlayers
                .find { it.discordId == command.discordId() }
        allPlayers.size() == 1
        persistedPlayer != null
        persistedPlayer.id != null
        persistedPlayer.name == command.name()
        persistedPlayer.createdAt != null
        persistedPlayer.updatedAt != null
        persistedPlayer.statistics.victoriesCount == 0
        persistedPlayer.statistics.lossesCount == 0
        persistedPlayer.statistics.rating == 1000
        persistedPlayer.statistics.mmr == 1000

        and:
        def allStatistics = playerStatisticsTestDataRepositoryAdapter.findAllPlayerStatistics()
        def persistedStatistics = allStatistics.find { it.id == persistedPlayer.statistics.id }
        allStatistics.size() == 1
        persistedStatistics != null
        persistedStatistics.victoriesCount == 0
        persistedStatistics.lossesCount == 0
        persistedStatistics.rating == 1000
        persistedStatistics.mmr == 1000
        persistedStatistics.createdAt != null
        persistedStatistics.updatedAt != null
    }
}

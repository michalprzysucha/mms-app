package com.onemanarmy.mms.player

import com.onemanarmy.mms.player.adapter.repository.PlayerRepositoryAdapter
import com.onemanarmy.mms.player.adapter.repository.PlayerStatisticsRepositoryAdapter
import com.onemanarmy.mms.player.dto.AddPlayerCommand
import spock.lang.Specification
import spock.lang.Subject

class PlayerServiceSpec extends Specification {

    PlayerRepositoryAdapter playerRepositoryAdapter = Mock()
    PlayerStatisticsRepositoryAdapter playerStatisticsRepositoryAdapter = Mock()

    @Subject
    PlayerService playerService = new PlayerService(
            playerRepositoryAdapter,
            playerStatisticsRepositoryAdapter
    )

    def "adds a player with initial statistics"() {
        given:
        def command = new AddPlayerCommand(PlayerSample.NAME, PlayerSample.DISCORD_ID)

        when:
        playerService.addPlayer(command)

        then:
        1 * playerStatisticsRepositoryAdapter.save(PlayerStatisticsSample.sample())
        1 * playerRepositoryAdapter.save(PlayerSample.sample()) >> UUID.randomUUID()
    }
}

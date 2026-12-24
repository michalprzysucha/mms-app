package com.onemanarmy.mms.player

import com.onemanarmy.mms.player.domain.Player

class PlayerSample {
    static final String NAME = "Alpha"
    static final Long DISCORD_ID = 123456789L

    static Player sample() {
        Player.builder()
                .id(UUID.randomUUID())
                .name(NAME)
                .discordId(DISCORD_ID)
                .statistics(PlayerStatisticsSample.sample())
                .build()
    }
}

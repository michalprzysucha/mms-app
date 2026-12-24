package com.onemanarmy.mms.player.dto;

public record AddPlayerCommand(
        String name,
        Long discordId
) {
}

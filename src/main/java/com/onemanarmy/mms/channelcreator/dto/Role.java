package com.onemanarmy.mms.channelcreator.dto;

import lombok.Builder;

@Builder
public record Role(net.dv8tion.jda.api.entities.Role discordRole) {
}

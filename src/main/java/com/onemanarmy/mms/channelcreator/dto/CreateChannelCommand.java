package com.onemanarmy.mms.channelcreator.dto;

import lombok.Builder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;

import java.util.List;

@Builder
public record CreateChannelCommand(
        Guild guild,
        String channelName,
        Member firstPlayer,
        Member secondPlayer,
        List<Role> roles
) {
}

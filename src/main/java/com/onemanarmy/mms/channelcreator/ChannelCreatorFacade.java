package com.onemanarmy.mms.channelcreator;

import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.requests.restaction.ChannelAction;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChannelCreatorFacade {

    private final ChannelCreatorService channelCreatorService;

    public ChannelAction<TextChannel> createChannel(CreateChannelCommand command) {
        return channelCreatorService.createChannel(command);
    }
}

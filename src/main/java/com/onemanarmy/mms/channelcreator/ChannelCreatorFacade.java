package com.onemanarmy.mms.channelcreator;

import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChannelCreatorFacade {

    private final ChannelCreatorService channelCreatorService;

    public void createChannel(CreateChannelCommand command) {
        channelCreatorService.createChannel(command);
    }
}

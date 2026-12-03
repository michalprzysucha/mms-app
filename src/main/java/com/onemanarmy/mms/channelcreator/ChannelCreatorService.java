package com.onemanarmy.mms.channelcreator;

import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand;
import lombok.extern.slf4j.Slf4j;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.requests.restaction.ChannelAction;
import org.springframework.stereotype.Service;

import java.util.EnumSet;

@Slf4j
@Service
class ChannelCreatorService {

    private static final EnumSet<Permission> NO_PERMISSIONS = EnumSet.noneOf(Permission.class);
    private static final EnumSet<Permission> PRIVATE_ACCESS_PERMISSIONS = EnumSet.of(
            Permission.VIEW_CHANNEL,
            Permission.MESSAGE_SEND,
            Permission.MESSAGE_HISTORY
    );


    void createChannel(CreateChannelCommand command) {
        log.info("Received command to create channel: {}", command);

        Guild guild = command.guild();
        var channelAction = guild.createTextChannel(command.channelName())
                .addPermissionOverride(guild.getPublicRole(), NO_PERMISSIONS, PRIVATE_ACCESS_PERMISSIONS)
                .addPermissionOverride(command.firstPlayer(), PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS)
                .addPermissionOverride(command.secondPlayer(), PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS);
        addRolesToChannel(command, channelAction);
        channelAction.queue(channel -> log.info("Channel created: {}", channel.getName()));
    }

    private void addRolesToChannel(CreateChannelCommand command, ChannelAction<TextChannel> action) {
        command.roles().forEach(role ->
                action.addPermissionOverride(role.discordRole(), PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS)
        );
    }
}

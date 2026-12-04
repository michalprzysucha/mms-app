package com.onemanarmy.mms.discordapi;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
class CreateChannelCommandRegistrator {

    static final String CREATE_CHANNEL_COMMAND_NAME = "create-channel";
    static final String CREATE_CHANNEL_COMMAND_DESCRIPTION = "Creates a new channel in the server";
    static final String FIRST_PLAYER = "first-player";
    static final String SECOND_PLAYER = "second-player";
    static final String FIRST_ROLE = "first-role";
    static final String SECOND_ROLE = "second-role";

    private final DiscordApiAdapter discordApiAdapter;
    private final CreateChannelCommandListener createChannelCommandListener;

    @EventListener(ApplicationReadyEvent.class)
    void registerCommand() {
        discordApiAdapter.addEventListener(createChannelCommandListener);
        log.debug("Registering command {}", CREATE_CHANNEL_COMMAND_NAME);

        discordApiAdapter.registerSlashCommand(
                CREATE_CHANNEL_COMMAND_NAME,
                CREATE_CHANNEL_COMMAND_DESCRIPTION,
                List.of(SlashCommandPermission.builder()
                        .permission(Permission.MANAGE_CHANNEL)
                        .build()),
                prepareOptions()
        );
    }

    private static SlashCommandOption[] prepareOptions() {
        return new SlashCommandOption[]{
                SlashCommandOption.builder()
                        .name(FIRST_PLAYER)
                        .description("First player in a match")
                        .type(OptionType.USER)
                        .required(true)
                        .build(),
                SlashCommandOption.builder()
                        .name(SECOND_PLAYER)
                        .description("Second player in a match")
                        .type(OptionType.USER)
                        .required(true)
                        .build(),
                SlashCommandOption.builder()
                        .name("channel-name")
                        .description("Name of the channel to create")
                        .type(OptionType.STRING)
                        .required(false)
                        .build(),
                SlashCommandOption.builder()
                        .name(FIRST_ROLE)
                        .description("First role to add to the channel")
                        .type(OptionType.ROLE)
                        .required(false)
                        .build(),
                SlashCommandOption.builder()
                        .name(SECOND_ROLE)
                        .description("Second role to add to the channel")
                        .type(OptionType.ROLE)
                        .required(false)
                        .build()
        };
    }
}

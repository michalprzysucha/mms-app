package com.onemanarmy.mms.discordapi;

import com.onemanarmy.mms.channelcreator.ChannelCreatorFacade;
import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand;
import com.onemanarmy.mms.channelcreator.dto.Role;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Slf4j
@Component
@RequiredArgsConstructor
class CreateChannelCommandListener extends ListenerAdapter {

    private static final String CREATE_CHANNEL_COMMAND_NAME = "create-channel";
    private static final String CREATE_CHANNEL_COMMAND_DESCRIPTION = "Creates a new channel in the server";
    private static final String FIRST_PLAYER = "first-player";
    private static final String SECOND_PLAYER = "second-player";
    private static final String FIRST_ROLE = "first-role";
    private static final String SECOND_ROLE = "second-role";

    private final DiscordApiAdapter discordApiAdapter;
    private final ChannelCreatorFacade channelCreatorFacade;

    @EventListener(ApplicationReadyEvent.class)
    void registerCommand() {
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

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (!event.getName().equals(CREATE_CHANNEL_COMMAND_NAME)) {
            return;
        }
        log.info("Received command: {}", CREATE_CHANNEL_COMMAND_NAME);

        Member firstPlayer = Objects.requireNonNull(
                event.getOption(FIRST_PLAYER)).getAsMember();
        Member secondPlayer = Objects.requireNonNull(
                event.getOption(SECOND_PLAYER)).getAsMember();
        String channelName = resolveChannelName(
                firstPlayer,
                secondPlayer,
                event.getOption("channel-name").getAsString());
        List<Role> roles = List.of(
                Role.builder().discordRole(event.getOption(FIRST_ROLE).getAsRole()).build(),
                Role.builder().discordRole(event.getOption(SECOND_ROLE).getAsRole()).build()
        );

        channelCreatorFacade.createChannel(
                toCreateChannelCommand(event.getGuild(), channelName, firstPlayer, secondPlayer, roles));
    }

    private static SlashCommandOption[] prepareOptions() {
        return new SlashCommandOption[] {
                SlashCommandOption.builder()
                        .name("channel-name")
                        .description("Name of the channel to create")
                        .type(OptionType.STRING)
                        .required(false)
                        .build(),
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

    private String resolveChannelName(Member firstPlayer, Member secondPlayer, String channelName) {
        if (channelName == null || channelName.isEmpty()) {
            return "%s-%s".formatted(
                    firstPlayer.getEffectiveName().toLowerCase(),
                    secondPlayer.getEffectiveName().toLowerCase());
        }
        return channelName;
    }

    private CreateChannelCommand toCreateChannelCommand(
            Guild guild, String channelName, Member firstPlayer, Member secondPlayer, List<Role> roles) {
        return CreateChannelCommand.builder()
                .guild(guild)
                .channelName(channelName)
                .firstPlayer(firstPlayer)
                .secondPlayer(secondPlayer)
                .roles(roles)
                .build();
    }
}

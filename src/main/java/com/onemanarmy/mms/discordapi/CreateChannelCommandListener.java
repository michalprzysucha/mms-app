package com.onemanarmy.mms.discordapi;

import com.onemanarmy.mms.channelcreator.ChannelCreatorFacade;
import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand;
import com.onemanarmy.mms.channelcreator.dto.Role;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.onemanarmy.mms.discordapi.CreateChannelCommandRegistrator.CREATE_CHANNEL_COMMAND_NAME;
import static com.onemanarmy.mms.discordapi.CreateChannelCommandRegistrator.FIRST_PLAYER;
import static com.onemanarmy.mms.discordapi.CreateChannelCommandRegistrator.FIRST_ROLE;
import static com.onemanarmy.mms.discordapi.CreateChannelCommandRegistrator.SECOND_PLAYER;
import static com.onemanarmy.mms.discordapi.CreateChannelCommandRegistrator.SECOND_ROLE;

@Slf4j
@Component
@RequiredArgsConstructor
class CreateChannelCommandListener extends ListenerAdapter {

    private final ChannelCreatorFacade channelCreatorFacade;
    private final ObservationRegistry observationRegistry;

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (!event.getName().equals(CREATE_CHANNEL_COMMAND_NAME)) {
            return;
        }

        Observation.createNotStarted("create-channel", observationRegistry)
                .lowCardinalityKeyValue("event", event.getName())
                .observe(() -> handleChannelCreation(event));
    }

    private void handleChannelCreation(SlashCommandInteractionEvent event) {
        log.info("Received command: {}", CREATE_CHANNEL_COMMAND_NAME);

        Member firstPlayer = Objects.requireNonNull(
                event.getOption(FIRST_PLAYER)).getAsMember();
        Member secondPlayer = Objects.requireNonNull(
                event.getOption(SECOND_PLAYER)).getAsMember();
        String channelName = resolveChannelName(
                firstPlayer,
                secondPlayer,
                event.getOption("channel-name"));
        List<Role> roles = resolveRoles(event.getOption(FIRST_ROLE), event.getOption(SECOND_ROLE));

        var action = channelCreatorFacade.createChannel(toCreateChannelCommand(
                event.getGuild(), channelName, firstPlayer, secondPlayer, roles));

        action.queue(
                channel -> {
                    log.info("Channel created: {}", channel.getName());
                    event.reply("Channel " + channel.getName() + " created successfully.")
                            .setEphemeral(true).queue();
                },
                error -> {
                    log.error("Failed to create channel", error);
                    event.reply("Failed to create channel: " + error.getMessage())
                            .setEphemeral(true).queue();
                }
        );
    }

    private String resolveChannelName(Member firstPlayer, Member secondPlayer, OptionMapping channelNameOption) {
        if (channelNameOption == null) {
            return "%s-%s".formatted(
                    firstPlayer.getEffectiveName().toLowerCase(),
                    secondPlayer.getEffectiveName().toLowerCase());
        }
        return channelNameOption.getAsString();
    }

    private List<Role> resolveRoles(OptionMapping firstRoleOption, OptionMapping secondRoleOption) {
        List<Role> roles = new ArrayList<>();
        if (firstRoleOption != null) {
            roles.add(Role.builder().discordRole(firstRoleOption.getAsRole()).build());
        }
        if (secondRoleOption != null) {
            roles.add(Role.builder().discordRole(secondRoleOption.getAsRole()).build());
        }
        return roles;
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

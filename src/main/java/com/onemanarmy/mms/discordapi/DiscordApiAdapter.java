package com.onemanarmy.mms.discordapi;

import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.hooks.EventListener;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
class DiscordApiAdapter {

    private final JDA discordApi;

    public void addEventListener(EventListener listener) {
        discordApi.addEventListener(listener);
    }

    public void registerSlashCommand(
            String commandName,
            String commandDescription,
            List<SlashCommandPermission> permissions,
            SlashCommandOption... options) {

        var command = Commands.slash(commandName, commandDescription);
        command.addOptions(Arrays.stream(options)
                .map(SlashCommandOption::toOptionData)
                .toList());
        permissions.forEach(slashCommandPermission ->
                command.setDefaultPermissions(DefaultMemberPermissions.enabledFor(slashCommandPermission.permission())));

        discordApi.upsertCommand(command).queue();
    }
}

package com.onemanarmy.mms.discordapi

import net.dv8tion.jda.api.Permission
import net.dv8tion.jda.api.interactions.commands.OptionType
import spock.lang.Specification
import spock.lang.Subject

class CreateChannelCommandRegistratorSpec extends Specification {

    DiscordApiAdapter discordApiAdapter = Mock()
    CreateChannelCommandListener createChannelCommandListener = Mock()

    @Subject
    CreateChannelCommandRegistrator registrator =
            new CreateChannelCommandRegistrator(discordApiAdapter, createChannelCommandListener)

    def "registers the create-channel listener and slash command"() {
        when:
        registrator.registerCommand()

        then:
        1 * discordApiAdapter.addEventListener(createChannelCommandListener)
        1 * discordApiAdapter.registerSlashCommand(
                "create-channel",
                "Creates a new channel in the server",
                { List<SlashCommandPermission> permissions ->
                    permissions*.permission == [Permission.MANAGE_CHANNEL]
                },
                _ as SlashCommandOption[]
        ) >> { String name, String description, List<SlashCommandPermission> permissions,
                SlashCommandOption[] options ->
            options*.name == ["first-player", "second-player", "channel-name", "first-role", "second-role"]
            options*.type == [OptionType.USER, OptionType.USER, OptionType.STRING, OptionType.ROLE, OptionType.ROLE]
            options*.required == [true, true, false, false, false]
        }
    }
}

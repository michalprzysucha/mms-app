package com.onemanarmy.mms.discordapi

import com.onemanarmy.mms.UnitTestBase
import com.onemanarmy.mms.channelcreator.ChannelCreatorFacade
import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand
import io.micrometer.observation.ObservationRegistry
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent
import spock.lang.Subject

import java.util.function.Consumer

class CreateChannelCommandListenerSpec extends UnitTestBase {

    ChannelCreatorFacade channelCreatorFacade = Mock()
    ObservationRegistry observationRegistry = ObservationRegistry.create()

    @Subject
    CreateChannelCommandListener listener = new CreateChannelCommandListener(channelCreatorFacade, observationRegistry)

    def "creates a channel with the default name and no roles"() {

        given:
        event.getName() >> "create-channel"
        event.getOption("first-player") >> firstPlayerOption
        event.getOption("second-player") >> secondPlayerOption
        event.getOption("channel-name") >> null
        event.getOption("first-role") >> null
        event.getOption("second-role") >> null
        event.getGuild() >> guild
        firstPlayerOption.getAsMember() >> firstPlayer
        secondPlayerOption.getAsMember() >> secondPlayer
        firstPlayer.getEffectiveName() >> "Alpha"
        secondPlayer.getEffectiveName() >> "Beta"
        channel.getName() >> "alpha-beta"

        when:
        listener.onSlashCommandInteraction(event)

        then:
        1 * channelCreatorFacade.createChannel({
            CreateChannelCommand command ->
                command.guild() == guild &&
                        command.channelName() == "alpha-beta" &&
                        command.firstPlayer() == firstPlayer &&
                        command.secondPlayer() == secondPlayer &&
                        command.roles().isEmpty()
        }) >> channelAction
        1 * channelAction.queue(_ as Consumer, _ as Consumer) >> { Consumer<TextChannel> success, Consumer<Throwable> failure ->
            success.accept(channel)
        }
        1 * event.reply("Channel alpha-beta created successfully.") >> replyAction
        1 * replyAction.setEphemeral(true) >> replyAction
        1 * replyAction.queue()
    }

    def "creates a channel with a custom name and both roles"() {
        given:
        event.getName() >> "create-channel"
        event.getOption("first-player") >> firstPlayerOption
        event.getOption("second-player") >> secondPlayerOption
        event.getOption("channel-name") >> channelNameOption
        event.getOption("first-role") >> firstRoleOption
        event.getOption("second-role") >> secondRoleOption
        event.getGuild() >> guild
        firstPlayerOption.getAsMember() >> firstPlayer
        secondPlayerOption.getAsMember() >> secondPlayer
        channelNameOption.getAsString() >> "grand-final"
        firstRoleOption.getAsRole() >> firstRole
        secondRoleOption.getAsRole() >> secondRole

        when:
        listener.onSlashCommandInteraction(event)

        then:
        1 * channelCreatorFacade.createChannel({
            CreateChannelCommand command ->
                command.guild() == guild &&
                        command.channelName() == "grand-final" &&
                        command.firstPlayer() == firstPlayer &&
                        command.secondPlayer() == secondPlayer &&
                        command.roles().size() == 2 &&
                        command.roles()[0].discordRole() == firstRole &&
                        command.roles()[1].discordRole() == secondRole
        }) >> channelAction
        1 * channelAction.queue(_ as Consumer, _ as Consumer)
    }

    def "replies ephemerally when channel creation fails"() {
        given:
        def error = new IllegalStateException("Discord unavailable")

        event.getName() >> "create-channel"
        event.getOption("first-player") >> firstPlayerOption
        event.getOption("second-player") >> secondPlayerOption
        event.getOption("channel-name") >> null
        event.getOption("first-role") >> null
        event.getOption("second-role") >> null
        event.getGuild() >> guild
        firstPlayerOption.getAsMember() >> firstPlayer
        secondPlayerOption.getAsMember() >> secondPlayer
        firstPlayer.getEffectiveName() >> "Alpha"
        secondPlayer.getEffectiveName() >> "Beta"

        when:
        listener.onSlashCommandInteraction(event)

        then:
        1 * channelCreatorFacade.createChannel(_ as CreateChannelCommand) >> channelAction
        1 * channelAction.queue(_ as Consumer, _ as Consumer) >> { Consumer<TextChannel> success, Consumer<Throwable> failure ->
            failure.accept(error)
        }
        1 * event.reply("Failed to create channel: Discord unavailable") >> replyAction
        1 * replyAction.setEphemeral(true) >> replyAction
        1 * replyAction.queue()
    }

    def "ignores commands with another name"() {
        given:
        def event = Mock(SlashCommandInteractionEvent)
        event.getName() >> "other-command"

        when:
        listener.onSlashCommandInteraction(event)

        then:
        0 * channelCreatorFacade._
        0 * event.reply(_)
    }
}

package com.onemanarmy.mms.channelcreator

import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand
import com.onemanarmy.mms.channelcreator.dto.Role
import net.dv8tion.jda.api.Permission
import net.dv8tion.jda.api.entities.Guild
import net.dv8tion.jda.api.entities.Member
import net.dv8tion.jda.api.entities.Role as DiscordRole
import net.dv8tion.jda.api.requests.restaction.ChannelAction
import spock.lang.Specification
import spock.lang.Subject

import java.util.EnumSet
import java.util.function.Consumer

class ChannelCreatorServiceSpec extends Specification {

    private static final EnumSet<Permission> PRIVATE_ACCESS_PERMISSIONS = EnumSet.of(
            Permission.VIEW_CHANNEL,
            Permission.MESSAGE_SEND,
            Permission.MESSAGE_HISTORY
    )
    private static final EnumSet<Permission> NO_PERMISSIONS = EnumSet.noneOf(Permission)

    @Subject
    ChannelCreatorService channelCreatorService = new ChannelCreatorService()

    def "creates a private text channel for the two roles and players"() {
        given:
        def guild = Mock(Guild)
        def publicRole = Mock(DiscordRole)
        def firstRole = Mock(DiscordRole)
        def secondRole = Mock(DiscordRole)
        def firstPlayer = Mock(Member)
        def secondPlayer = Mock(Member)
        def channelAction = Mock(ChannelAction)
        def command = new CreateChannelCommand(
                guild,
                "match-room",
                firstPlayer,
                secondPlayer,
                [new Role(firstRole), new Role(secondRole)]
        )

        when:
        channelCreatorService.createChannel(command)

        then:
        1 * guild.createTextChannel("match-room") >> channelAction
        1 * guild.getPublicRole() >> publicRole
        1 * channelAction.addPermissionOverride(publicRole, NO_PERMISSIONS, PRIVATE_ACCESS_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(firstRole, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(secondRole, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(firstPlayer, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(secondPlayer, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.queue(_ as Consumer)
    }
}

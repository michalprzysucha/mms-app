package com.onemanarmy.mms.channelcreator

import com.onemanarmy.mms.UnitTestBase
import com.onemanarmy.mms.channelcreator.dto.CreateChannelCommand
import com.onemanarmy.mms.channelcreator.dto.Role
import net.dv8tion.jda.api.Permission
import net.dv8tion.jda.api.entities.Role as DiscordRole
import spock.lang.Subject

class ChannelCreatorServiceSpec extends UnitTestBase {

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
        def publicRole = Mock(DiscordRole)
        def command = new CreateChannelCommand(
                guild,
                "match-room",
                firstPlayer,
                secondPlayer,
                [new Role(firstRole), new Role(secondRole)]
        )

        when:
        def result = channelCreatorService.createChannel(command)

        then:
        result == channelAction
        1 * guild.createTextChannel("match-room") >> channelAction
        1 * guild.getPublicRole() >> publicRole
        1 * channelAction.addPermissionOverride(publicRole, NO_PERMISSIONS, PRIVATE_ACCESS_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(firstRole, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(secondRole, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(firstPlayer, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
        1 * channelAction.addPermissionOverride(secondPlayer, PRIVATE_ACCESS_PERMISSIONS, NO_PERMISSIONS) >> channelAction
    }
}

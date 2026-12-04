package com.onemanarmy.mms

import net.dv8tion.jda.api.entities.Guild
import net.dv8tion.jda.api.entities.Member
import net.dv8tion.jda.api.entities.Role
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent
import net.dv8tion.jda.api.interactions.commands.OptionMapping
import net.dv8tion.jda.api.requests.restaction.ChannelAction
import net.dv8tion.jda.api.requests.restaction.interactions.ReplyCallbackAction
import spock.lang.Specification

class UnitTestBase extends Specification{
    def event = Mock(SlashCommandInteractionEvent)
    def guild = Mock(Guild)
    def firstPlayer = Mock(Member)
    def secondPlayer = Mock(Member)
    def firstRole = Mock(Role)
    def secondRole = Mock(Role)
    def firstRoleOption = Mock(OptionMapping)
    def secondRoleOption = Mock(OptionMapping)
    def firstPlayerOption = Mock(OptionMapping)
    def secondPlayerOption = Mock(OptionMapping)
    def channelAction = Mock(ChannelAction)
    def channel = Mock(TextChannel)
    def replyAction = Mock(ReplyCallbackAction)
    def channelNameOption = Mock(OptionMapping)
}

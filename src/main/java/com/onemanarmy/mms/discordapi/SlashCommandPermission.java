package com.onemanarmy.mms.discordapi;

import lombok.Builder;
import net.dv8tion.jda.api.Permission;

@Builder
record SlashCommandPermission(Permission permission) {
}

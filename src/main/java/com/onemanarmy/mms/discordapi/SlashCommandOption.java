package com.onemanarmy.mms.discordapi;

import lombok.Builder;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

@Builder
record SlashCommandOption(
        OptionType type,
        String name,
        String description,
        boolean required
) {
    public OptionData toOptionData() {
        return new OptionData(type, name, description, required);
    }
}

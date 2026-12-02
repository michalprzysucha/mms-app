package com.onemanarmy.mms.discordapi;

import lombok.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Value
@ConfigurationProperties("discord")
class DiscordApiProperties {

    String token;
}

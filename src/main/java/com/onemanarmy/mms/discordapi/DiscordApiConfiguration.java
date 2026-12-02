package com.onemanarmy.mms.discordapi;

import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.JDABuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static net.dv8tion.jda.api.requests.GatewayIntent.MESSAGE_CONTENT;

@Configuration
@RequiredArgsConstructor
class DiscordApiConfiguration {

    private final DiscordApiProperties properties;

    @Bean
    public DiscordApiAdapter discordApi() {
        return new DiscordApiAdapter(JDABuilder.createDefault(properties.getToken())
                .enableIntents(MESSAGE_CONTENT)
                .build());
    }
}

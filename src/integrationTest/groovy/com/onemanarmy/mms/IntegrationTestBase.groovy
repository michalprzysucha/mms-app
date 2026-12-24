package com.onemanarmy.mms

import com.onemanarmy.mms.discordapi.DiscordApiAdapter
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.PostgreSQLContainer
import spock.lang.Specification

import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.NONE

@ActiveProfiles("integrationTest")
@SpringBootTest(webEnvironment = NONE)
class IntegrationTestBase extends Specification {
    @MockitoBean(name = "discordApi")
    DiscordApiAdapter discordApiAdapter

    private static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:19.0-alpine3.24")
            .withDatabaseName("mms")
            .withUsername("mms")
            .withPassword("mms")

    static {
        POSTGRES.start()
    }

    @DynamicPropertySource
    static void configureDatasource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl)
        registry.add("spring.datasource.username", POSTGRES::getUsername)
        registry.add("spring.datasource.password", POSTGRES::getPassword)
    }
}

package com.onemanarmy.mms.player.adapter.repository;

import com.onemanarmy.mms.player.domain.Player;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PlayerRepositoryAdapter {

    private final PlayerJpaRepository playerJpaRepository;

    public UUID createPlayer(Player player) {
        return playerJpaRepository.save(PlayerEntity.from(player)).getId();
    }
}

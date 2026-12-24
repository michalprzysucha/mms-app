package com.onemanarmy.mms.player.adapter.repository;

import com.onemanarmy.mms.player.domain.Player;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PlayerRepositoryAdapter {

    private final PlayerJpaRepository playerJpaRepository;

    public Player save(Player player) {
        return playerJpaRepository.save(PlayerEntity.from(player)).toDomain();
    }
}

package com.onemanarmy.mms.player.adapter.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface PlayerStatisticsJpaRepository extends JpaRepository<PlayerStatisticsEntity, UUID> {
}

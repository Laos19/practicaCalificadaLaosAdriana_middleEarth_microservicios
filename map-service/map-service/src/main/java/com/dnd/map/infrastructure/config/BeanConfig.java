package com.dnd.map.infrastructure.config;

import com.dnd.map.application.port.input.CharacterPlacementUseCase;
import com.dnd.map.application.port.input.MapZoneUseCase;
import com.dnd.map.application.port.output.CharacterPositionRepository;
import com.dnd.map.application.port.output.MapZoneRepository;
import com.dnd.map.application.service.CharacterPlacementApplicationService;
import com.dnd.map.application.service.MapZoneApplicationService;
import com.dnd.map.infrastructure.adapter.outbound.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public MapZoneRepository mapZoneRepository(MapZoneJpaRepository jpa) {
        return new JpaMapZoneRepositoryAdapter(jpa);
    }
    @Bean
    public CharacterPositionRepository characterPositionRepository(CharacterPositionJpaRepository jpa) {
        return new JpaCharacterPositionRepositoryAdapter(jpa);
    }
    @Bean
    public MapZoneUseCase mapZoneUseCase(MapZoneRepository repo) {
        return new MapZoneApplicationService(repo);
    }
    @Bean
    public CharacterPlacementUseCase characterPlacementUseCase(CharacterPositionRepository posRepo,
                                                                MapZoneRepository zoneRepo) {
        return new CharacterPlacementApplicationService(posRepo, zoneRepo);
    }
}

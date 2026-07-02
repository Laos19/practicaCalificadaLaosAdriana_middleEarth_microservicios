package com.dnd.map.infrastructure.adapter.outbound;

import com.dnd.map.domain.model.CharacterMapPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CharacterPositionJpaRepository extends JpaRepository<CharacterMapPosition, Long> {
    Optional<CharacterMapPosition> findByCharacterId(Long characterId);
    void deleteByCharacterId(Long characterId);
}

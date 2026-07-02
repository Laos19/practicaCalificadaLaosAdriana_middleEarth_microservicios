package com.dnd.map.application.port.output;

import com.dnd.map.domain.model.CharacterMapPosition;
import java.util.List;
import java.util.Optional;

public interface CharacterPositionRepository {
    CharacterMapPosition save(CharacterMapPosition position);
    List<CharacterMapPosition> findAll();
    Optional<CharacterMapPosition> findByCharacterId(Long characterId);
    void deleteByCharacterId(Long characterId);
}

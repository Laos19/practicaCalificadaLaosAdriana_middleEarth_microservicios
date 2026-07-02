package com.dnd.map.infrastructure.adapter.outbound;

import com.dnd.map.application.port.output.CharacterPositionRepository;
import com.dnd.map.domain.model.CharacterMapPosition;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

public class JpaCharacterPositionRepositoryAdapter implements CharacterPositionRepository {

    private final CharacterPositionJpaRepository jpaRepository;

    public JpaCharacterPositionRepositoryAdapter(CharacterPositionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public CharacterMapPosition save(CharacterMapPosition position) {
        return jpaRepository.save(position);
    }

    @Override
    public List<CharacterMapPosition> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<CharacterMapPosition> findByCharacterId(Long characterId) {
        return jpaRepository.findByCharacterId(characterId);
    }

    @Override
    @Transactional
    public void deleteByCharacterId(Long characterId) {
        jpaRepository.deleteByCharacterId(characterId);
    }
}

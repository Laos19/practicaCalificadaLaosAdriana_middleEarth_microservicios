package com.dnd.map.infrastructure.adapter.outbound;

import com.dnd.map.application.port.output.MapZoneRepository;
import com.dnd.map.domain.model.MapZone;
import java.util.List;
import java.util.Optional;

public class JpaMapZoneRepositoryAdapter implements MapZoneRepository {

    private final MapZoneJpaRepository jpaRepository;

    public JpaMapZoneRepositoryAdapter(MapZoneJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public MapZone save(MapZone zone) {
        return jpaRepository.save(zone);
    }

    @Override
    public List<MapZone> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<MapZone> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<MapZone> findByAllowedRacesContaining(String raceName) {
        return jpaRepository.findByAllowedRacesContaining(raceName);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

package com.dnd.map.infrastructure.adapter.outbound;

import com.dnd.map.domain.model.MapZone;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MapZoneJpaRepository extends JpaRepository<MapZone, Long> {
    List<MapZone> findByAllowedRacesContaining(String raceName);
}

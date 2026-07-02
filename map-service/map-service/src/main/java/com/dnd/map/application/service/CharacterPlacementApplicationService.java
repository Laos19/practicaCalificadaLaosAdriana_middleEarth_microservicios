package com.dnd.map.application.service;

import com.dnd.map.application.port.input.CharacterPlacementUseCase;
import com.dnd.map.application.port.output.CharacterPositionRepository;
import com.dnd.map.application.port.output.MapZoneRepository;
import com.dnd.map.domain.model.CharacterMapPosition;
import com.dnd.map.domain.model.MapZone;
import java.util.List;

public class CharacterPlacementApplicationService implements CharacterPlacementUseCase {

    private final CharacterPositionRepository positionRepository;
    private final MapZoneRepository zoneRepository;

    public CharacterPlacementApplicationService(CharacterPositionRepository positionRepository,
                                                MapZoneRepository zoneRepository) {
        this.positionRepository = positionRepository;
        this.zoneRepository = zoneRepository;
    }

    @Override
    public CharacterMapPosition placeCharacter(Long characterId, String characterName,
                                               String raceName, String icon) {
        positionRepository.findByCharacterId(characterId)
                .ifPresent(pos -> positionRepository.deleteByCharacterId(characterId));

        List<MapZone> validZones = zoneRepository.findByAllowedRacesContaining(raceName);

        if (validZones.isEmpty()) {
            throw new RuntimeException(
                "No hay zonas del mapa configuradas para la raza: " + raceName +
                ". Pide a un administrador que configure las zonas para esa raza."
            );
        }

        MapZone selectedZone = validZones.get((int)(Math.random() * validZones.size()));

        double[] pos = selectedZone.randomPositionInZone();

        double posX = Math.max(1, Math.min(99, pos[0]));
        double posY = Math.max(1, Math.min(99, pos[1]));

        CharacterMapPosition position = new CharacterMapPosition(
            characterId, characterName, raceName, icon, posX, posY, selectedZone
        );

        return positionRepository.save(position);
    }

    @Override
    public List<CharacterMapPosition> getAllPositions() {
        return positionRepository.findAll();
    }

    @Override
    public CharacterMapPosition getPositionByCharacterId(Long characterId) {
        return positionRepository.findByCharacterId(characterId)
                .orElseThrow(() -> new RuntimeException(
                    "El personaje con id " + characterId + " no está en el mapa"));
    }

    @Override
    public CharacterMapPosition updateIcon(Long characterId, String newIcon) {
        CharacterMapPosition position = getPositionByCharacterId(characterId);
        position.setIcon(newIcon);
        return positionRepository.save(position);
    }

    @Override
    public void removeCharacter(Long characterId) {
        positionRepository.deleteByCharacterId(characterId);
    }
}

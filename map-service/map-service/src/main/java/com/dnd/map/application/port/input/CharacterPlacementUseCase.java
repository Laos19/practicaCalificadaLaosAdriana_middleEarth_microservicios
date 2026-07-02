package com.dnd.map.application.port.input;

import com.dnd.map.domain.model.CharacterMapPosition;
import java.util.List;

public interface CharacterPlacementUseCase {

    CharacterMapPosition placeCharacter(Long characterId, String characterName,
                                        String raceName, String icon);

    List<CharacterMapPosition> getAllPositions();
    
    CharacterMapPosition getPositionByCharacterId(Long characterId);

    CharacterMapPosition updateIcon(Long characterId, String newIcon);
    
    void removeCharacter(Long characterId);
}

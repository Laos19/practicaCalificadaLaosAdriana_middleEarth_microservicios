package com.dnd.map.infrastructure.adapter.inbound;

import com.dnd.map.application.port.input.CharacterPlacementUseCase;
import com.dnd.map.domain.model.CharacterMapPosition;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/map/characters")
public class CharacterMapRestController {

    private final CharacterPlacementUseCase placementUseCase;

    public CharacterMapRestController(CharacterPlacementUseCase placementUseCase) {
        this.placementUseCase = placementUseCase;
    }

    @GetMapping
    public List<CharacterMapPosition> getAllPositions() {
        return placementUseCase.getAllPositions();
    }

    @GetMapping("/{characterId}")
    public CharacterMapPosition getPosition(@PathVariable Long characterId) {
        return placementUseCase.getPositionByCharacterId(characterId);
    }
    
    @PostMapping("/place")
    public CharacterMapPosition placeCharacter(@RequestBody Map<String, Object> request) {
        Long characterId    = toLong(request.get("characterId"));
        String characterName = (String) request.get("characterName");
        String raceName     = (String) request.get("raceName");
        String icon         = (String) request.getOrDefault("icon", "⚔️");
        return placementUseCase.placeCharacter(characterId, characterName, raceName, icon);
    }

    @PatchMapping("/{characterId}/icon")
    public CharacterMapPosition updateIcon(@PathVariable Long characterId,
                                           @RequestBody Map<String, String> body) {
        String newIcon = body.get("icon");
        return placementUseCase.updateIcon(characterId, newIcon);
    }

    @DeleteMapping("/{characterId}")
    public ResponseEntity<Void> removeCharacter(@PathVariable Long characterId) {
        placementUseCase.removeCharacter(characterId);
        return ResponseEntity.noContent().build();
    }

    private Long toLong(Object value) {
        if (value instanceof Number) return ((Number) value).longValue();
        return Long.parseLong(value.toString());
    }
}

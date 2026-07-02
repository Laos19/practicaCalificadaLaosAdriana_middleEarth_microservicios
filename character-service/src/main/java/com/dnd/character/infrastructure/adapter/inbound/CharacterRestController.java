package com.dnd.character.infrastructure.adapter.inbound;

import com.dnd.character.application.service.CharacterApplicationService;
import com.dnd.character.application.port.input.GetCharacterUseCase;
import com.dnd.shared.CharacterDTO;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/characters")
public class CharacterRestController {

    private final CharacterApplicationService characterApplicationService;
    private final GetCharacterUseCase getCharacterUseCase;

    public CharacterRestController(CharacterApplicationService characterApplicationService,
                                    GetCharacterUseCase getCharacterUseCase) {
        this.characterApplicationService = characterApplicationService;
        this.getCharacterUseCase = getCharacterUseCase;
    }

    @PostMapping
    public CharacterDTO createCharacter(@RequestBody Map<String, String> request) {
        String name      = request.get("name");
        String race      = request.get("race");
        String className = request.get("className");
        String method    = request.getOrDefault("method", "standard");
        String icon      = request.get("icon");
        return characterApplicationService.createCharacter(name, race, className, method, icon);
    }

    @GetMapping
    public List<CharacterDTO> getAllCharacters() {
        return getCharacterUseCase.getAllCharacters();
    }

    @GetMapping("/{id}")
    public CharacterDTO getCharacterById(@PathVariable Long id) {
        return getCharacterUseCase.getCharacterById(id);
    }
}
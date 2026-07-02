package com.dnd.map.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "character_map_positions")
public class CharacterMapPosition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long characterId;

    private String characterName;
    private String raceName;
    private String icon;        

    private double posX;
    private double posY;

    @ManyToOne
    @JoinColumn(name = "zone_id")
    private MapZone zone;

    public CharacterMapPosition() {}

    public CharacterMapPosition(Long characterId, String characterName,
                                String raceName, String icon,
                                double posX, double posY, MapZone zone) {
        this.characterId = characterId;
        this.characterName = characterName;
        this.raceName = raceName;
        this.icon = icon;
        this.posX = posX;
        this.posY = posY;
        this.zone = zone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCharacterId() { return characterId; }
    public void setCharacterId(Long characterId) { this.characterId = characterId; }
    public String getCharacterName() { return characterName; }
    public void setCharacterName(String characterName) { this.characterName = characterName; }
    public String getRaceName() { return raceName; }
    public void setRaceName(String raceName) { this.raceName = raceName; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public double getPosX() { return posX; }
    public void setPosX(double posX) { this.posX = posX; }
    public double getPosY() { return posY; }
    public void setPosY(double posY) { this.posY = posY; }
    public MapZone getZone() { return zone; }
    public void setZone(MapZone zone) { this.zone = zone; }
}

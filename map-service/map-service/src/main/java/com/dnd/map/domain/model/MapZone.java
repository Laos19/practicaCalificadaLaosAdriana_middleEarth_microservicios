package com.dnd.map.domain.model;

import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name = "map_zones")
public class MapZone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;           
    private String description;

    private double centerX;
    private double centerY;

    private double radius;

    private String color;

    @Column(length = 500)
    private String allowedRaces;

    public MapZone() {}

    public MapZone(String name, String description, double centerX, double centerY,
                   double radius, String color, String allowedRaces) {
        this.name = name;
        this.description = description;
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
        this.color = color;
        this.allowedRaces = allowedRaces;
    }

    public List<String> getAllowedRaceList() {
        if (allowedRaces == null || allowedRaces.isBlank()) return List.of();
        return List.of(allowedRaces.split(","));
    }

    public double[] randomPositionInZone() {
        double angle = Math.random() * 2 * Math.PI;
        double distance = Math.random() * radius * 0.8; 
        return new double[]{
            centerX + distance * Math.cos(angle),
            centerY + distance * Math.sin(angle)
        };
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getCenterX() { return centerX; }
    public void setCenterX(double centerX) { this.centerX = centerX; }
    public double getCenterY() { return centerY; }
    public void setCenterY(double centerY) { this.centerY = centerY; }
    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getAllowedRaces() { return allowedRaces; }
    public void setAllowedRaces(String allowedRaces) { this.allowedRaces = allowedRaces; }
}

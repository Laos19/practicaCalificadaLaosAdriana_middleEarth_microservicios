package com.dnd.map.infrastructure.config;

import com.dnd.map.domain.model.MapZone;
import com.dnd.map.infrastructure.adapter.outbound.MapZoneJpaRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MapDataInitializer implements ApplicationRunner {

    private final MapZoneJpaRepository zoneRepository;

    public MapDataInitializer(MapZoneJpaRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (zoneRepository.count() > 0) return;

        zoneRepository.save(new MapZone("La Comarca",
            "Tierra natal de los Hobbits, verdes colinas y aldeas tranquilas",
            28.0, 38.0, 5.0, "#7cb518", "Hobbit,Halfling"));

        zoneRepository.save(new MapZone("Rivendell",
            "El último refugio homely, ciudad élfica oculta entre los montes",
            47.0, 30.0, 4.0, "#a8dadc", "Elf,High Elf,Wood Elf"));

        zoneRepository.save(new MapZone("Bosque Negro",
            "Denso bosque oscuro, hogar de los Elfos Silvanos",
            62.0, 28.0, 7.0, "#2d6a4f", "Elf,Wood Elf,Dark Elf"));

        zoneRepository.save(new MapZone("Erebor",
            "La Montaña Solitaria, reino de los Enanos bajo la roca",
            65.0, 22.0, 4.5, "#8b5e3c", "Dwarf,Mountain Dwarf,Hill Dwarf"));

        zoneRepository.save(new MapZone("Minas Tirith",
            "La ciudad blanca de Gondor, bastión de los Hombres",
            48.0, 68.0, 5.0, "#f0f0f0", "Human"));

        zoneRepository.save(new MapZone("Rohan",
            "Las llanuras de los Jinetes de Rohan, tierra de los Rohirrim",
            38.0, 62.0, 8.0, "#f4d35e", "Human"));

        zoneRepository.save(new MapZone("Mordor",
            "La tierra sombría donde las sombras se extienden, reino de Sauron",
            68.0, 72.0, 9.0, "#3a0a0a", "Orc,Half-Orc,Tiefling"));

        zoneRepository.save(new MapZone("Isengard",
            "La fortaleza de Saruman, tierra de máquinas y ejércitos Uruk",
            35.0, 55.0, 4.0, "#555555", "Half-Orc,Gnome,Tiefling"));

        zoneRepository.save(new MapZone("Lothlórien",
            "El bosque dorado de Galadriel, joya de los Elfos del Oeste",
            42.0, 52.0, 5.5, "#d4af37", "Elf,High Elf,Half-Elf"));

        System.out.println("Zonas de la Tierra Media inicializadas correctamente.");
    }
}
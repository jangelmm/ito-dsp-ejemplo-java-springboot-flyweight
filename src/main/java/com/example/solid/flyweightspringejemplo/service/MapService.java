package com.example.solid.flyweightspringejemplo.service;

import com.example.solid.flyweightspringejemplo.poi.IconFactory;
import com.example.solid.flyweightspringejemplo.poi.PointOfInterestIcon;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class MapService {

    private final IconFactory iconFactory; // Inyectamos la fábrica

    // 4. El "Cliente" almacena el estado extrínseco + la referencia al flyweight
    // Usamos una clase interna 'PointOfInterest' para representar el contexto
    private static class PointOfInterest {
        // Estado Extrínseco
        private final double latitude;
        private final double longitude;
        // Referencia al Flyweight
        private final PointOfInterestIcon icon;

        PointOfInterest(double latitude, double longitude, PointOfInterestIcon icon) {
            this.latitude = latitude; this.longitude = longitude; this.icon = icon;
        }

        String draw() {
            return icon.draw(latitude, longitude);
        }
    }

    private final List<PointOfInterest> points = new ArrayList<>();
    private final Random random = new Random();

    public MapService(IconFactory iconFactory) {
        this.iconFactory = iconFactory;
    }

    public List<String> loadMap(int numberOfPoints) {
        System.out.println("--- Cargando " + numberOfPoints + " Puntos de Interés ---");
        points.clear();
        String[] types = {"Restaurante", "Hospital", "Gasolinera"};
        List<String> logs = new ArrayList<>();

        for (int i = 0; i < numberOfPoints; i++) {
            // 1. Obtener tipo aleatorio
            String randomType = types[random.nextInt(types.length)];

            // 2. ¡Magia! Pedir el icono a la fábrica
            // Esto devolverá una instancia existente si ya se cargó
            PointOfInterestIcon icon = iconFactory.getIcon(randomType);

            // 3. Crear el POI con su estado extrínseco (lat/lon)
            double lat = random.nextDouble() * 180 - 90;
            double lon = random.nextDouble() * 360 - 180;

            PointOfInterest poi = new PointOfInterest(lat, lon, icon);
            points.add(poi);

            if(i < 10) logs.add(poi.draw()); // Solo loguea los primeros 10
        }

        System.out.println("--- Carga Completa ---");
        logs.add("...y " + (numberOfPoints - 10) + " puntos más.");
        return logs;
    }

    public String getStats() {
        return String.format(
                "Total de Puntos de Interés (POIs) en memoria: %d. " +
                        "Total de Iconos (Flyweights) en caché: %d.",
                points.size(),
                iconFactory.getCacheSize()
        );
    }
}
package com.example.solid.flyweightspringejemplo.poi;

import java.util.concurrent.TimeUnit;

// 2. El Flyweight Concreto
public class ConcretePointOfInterestIcon implements PointOfInterestIcon {

    // Estado Intrínseco (inmutable y compartido)
    private final String type;
    private final byte[] iconData; // Este es el dato pesado que queremos compartir

    public ConcretePointOfInterestIcon(String type) {
        this.type = type;
        // Simulación de una operación costosa: cargar el icono desde el disco
        try {
            System.out.println(">> CARGANDO de disco (costoso) el icono para: " + type);
            TimeUnit.MILLISECONDS.sleep(500); // Simula 500ms de carga
            this.iconData = ("ICON_DATA_FOR_" + type).getBytes();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getType() {
        return this.type;
    }

    @Override
    public String draw(double latitude, double longitude) {
        // Usa el estado intrínseco (type) y el extrínseco (lat, lon)
        return String.format("Dibujando icono '%s' en [%.4f, %.4f]",
                type, latitude, longitude);
    }
}
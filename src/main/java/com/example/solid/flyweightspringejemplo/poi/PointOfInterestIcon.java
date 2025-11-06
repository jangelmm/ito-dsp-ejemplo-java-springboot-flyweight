package com.example.solid.flyweightspringejemplo.poi;

// 1. La Interfaz Flyweight
public interface PointOfInterestIcon {
    // Método que acepta el estado extrínseco
    String draw(double latitude, double longitude);
    String getType();
}
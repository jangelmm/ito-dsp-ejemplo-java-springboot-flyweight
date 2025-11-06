package com.example.solid.flyweightspringejemplo.poi;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// 3. La Fábrica de Flyweights (gestionada como Singleton por Spring)
@Service
public class IconFactory {

    // El caché (pool) de flyweights. Usamos ConcurrentHashMap para seguridad en hilos.
    private final Map<String, PointOfInterestIcon> iconCache = new ConcurrentHashMap<>();

    public PointOfInterestIcon getIcon(String type) {
        // computeIfAbsent es una forma atómica y eficiente de manejar el caché
        // 1. Busca la 'key' (type)
        // 2. Si existe, la devuelve.
        // 3. Si no, ejecuta la lambda, guarda el resultado en el map y lo devuelve.
        return iconCache.computeIfAbsent(type, key -> {
            // Esta lambda solo se ejecuta si el icono no está en el caché
            return new ConcretePointOfInterestIcon(key);
        });
    }

    public int getCacheSize() {
        return iconCache.size();
    }
}
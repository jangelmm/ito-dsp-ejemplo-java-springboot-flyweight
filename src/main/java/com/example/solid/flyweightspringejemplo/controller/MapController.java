package com.example.solid.flyweightspringejemplo.controller;

import com.example.solid.flyweightspringejemplo.service.MapService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/map")
public class MapController {

    private final MapService mapService;

    public MapController(MapService mapService) { this.mapService = mapService; }

    @GetMapping("/load")
    public ResponseEntity<Map<String, Object>> loadMap(
            @RequestParam(defaultValue = "1000000") int total) {

        List<String> logs = mapService.loadMap(total);
        String stats = mapService.getStats();

        Map<String, Object> response = new HashMap<>();
        response.put("stats", stats);
        response.put("logs", logs);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/stats")
    public ResponseEntity<String> getStats() {
        return ResponseEntity.ok(mapService.getStats());
    }
}
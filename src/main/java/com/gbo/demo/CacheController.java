package com.gbo.demo;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController()
@RequestMapping("/cache")
class CacheController {

    private final CacheService _cacheService;

    public CacheController(CacheService cacheService) {
        this._cacheService = cacheService;
    }

    @GetMapping("{key}")
    public ResponseEntity<String> getValue(@PathVariable String key) {
        try {
            String value = this._cacheService.get(key);

            return  ResponseEntity.ok(value);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping()
    public ResponseEntity<String> addValue(@RequestBody CacheEntry entry) {
        try {
            this._cacheService.put(entry.getKey(), entry.getValue());
            return ResponseEntity.created(URI.create("/cache/" + entry.getKey()))
                                 .build();
        } catch(Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
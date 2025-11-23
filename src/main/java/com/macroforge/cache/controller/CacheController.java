package com.macroforge.cache.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.cache.client.CoreapiClient;
@RestController
@RequestMapping("/cache")
public class CacheController {
    private final CoreapiClient coreapiClient;
    public CacheController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getCache(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "cache-service data for ID: " + id;
    }
}

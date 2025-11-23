package com.macroforge.cache.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.cache.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class CacheController {
    private final CoreapiClient coreapiClient;
    public CacheController(String unusedParam, CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getCache(String unusedParam, @PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}

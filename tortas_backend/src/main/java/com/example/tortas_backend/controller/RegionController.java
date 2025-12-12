package com.example.tortas_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tortas_backend.model.Region;
import com.example.tortas_backend.service.RegionService;

@RestController
@RequestMapping("/region")
public class RegionController {
    @Autowired
    private RegionService regionservice;

    @PostMapping
    public ResponseEntity<?> regionAlmacenar(@RequestBody Region region) {
        return regionservice.regionAlmacenar(region);

    }
}

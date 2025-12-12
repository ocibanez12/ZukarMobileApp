package com.example.tortas_backend.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.ComunaDTO;
import com.example.tortas_backend.dto.ComunaResponse;
import com.example.tortas_backend.model.Comuna;
import com.example.tortas_backend.model.Region;
import com.example.tortas_backend.repository.ComunaRepository;
import com.example.tortas_backend.repository.RegionRepository;

@Service
public class ComunaService {

    private final ComunaRepository comunaRepository;
    private final RegionRepository regionRepository;

    public ComunaService(ComunaRepository comunaRepository, RegionRepository regionRepository) {
        this.comunaRepository = comunaRepository;
        this.regionRepository = regionRepository;
    }

    public List<ComunaResponse> getAll() {
        return comunaRepository.findAll().stream().map(c -> new ComunaResponse(
                        c.getComunaId(),
                        c.getNombreComuna(),
                        c.getRegion().getId(),
                        c.getRegion().getNombre()
                ))
                .collect(Collectors.toList());
    }

    public ComunaResponse create(ComunaDTO dto) {
        Region region = regionRepository.findById(dto.getRegionId()).orElseThrow(() -> new RuntimeException("Región no encontrada"));

        Comuna comuna = new Comuna(dto.getNombreComuna(), region);
        Comuna saved = comunaRepository.save(comuna);

        return new ComunaResponse(
                saved.getComunaId(),
                saved.getNombreComuna(),
                region.getId(),
                region.getNombre()
        );
    }
}

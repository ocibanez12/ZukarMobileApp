package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.Region;

public interface RegionRepository extends JpaRepository<Region, String> {
    public Region findByCodigo(String codigo);
}

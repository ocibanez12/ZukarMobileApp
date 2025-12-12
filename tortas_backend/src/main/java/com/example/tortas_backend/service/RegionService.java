package com.example.tortas_backend.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.RegionResponse;
import com.example.tortas_backend.model.Region;
import com.example.tortas_backend.repository.RegionRepository;
import com.example.tortas_backend.util.Util;

@Service
public class RegionService {
    private RegionRepository regionRepository;

    public ResponseEntity<?> regionAlmacenar(Region region){
        Util util = new Util();

        RegionResponse response = new RegionResponse();

        Region validacion = regionRepository.findByCodigo(region.getCodigo());
        
        if(validacion == null) {
            region.setId(util.generarID());

            regionRepository.save(region);

            response.setEstado("Ingresado");
            response.setMensaje("Region" + region.getCodigo() + "almacenada correctamente");
            response.setRegion(region);

            return ResponseEntity.ok(response);
        } else {
            response.setEstado("Error");
            response.setMensaje("Codigo" + region.getCodigo() + "ya ingresado");
            response.setRegion(region);

            return ResponseEntity.ok(response);
        }


    }
}

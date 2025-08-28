package com.healthcare.controller;

import com.healthcare.service.GoogleMapsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/maps")
@RequiredArgsConstructor
public class GoogleMapsController {

    private final GoogleMapsService googleMapsService;

    /**
     * Generic endpoint: directions from any origin to any destination
     */
    @GetMapping("/directions")
    public Mono<ResponseEntity<String>> getDirections(@RequestParam String origin,
                                                      @RequestParam String destination) {
        return googleMapsService.getDirections(origin, destination)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /**
     * New endpoint: directions from patient's location to clinic
     * Example:
     * GET /api/maps/patient-to-clinic?patientLocation=Patient+Address&clinicAddress=Clinic+Address
     */
    @GetMapping("/patient-to-clinic")
    public Mono<ResponseEntity<String>> getDirectionsToClinic(@RequestParam String patientLocation,
                                                              @RequestParam String clinicAddress) {
        return googleMapsService.getDirections(patientLocation, clinicAddress)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
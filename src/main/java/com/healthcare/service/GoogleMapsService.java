package com.healthcare.service;

import reactor.core.publisher.Mono;

public interface GoogleMapsService {
    Mono<String> getDirections(String origin, String destination);
}
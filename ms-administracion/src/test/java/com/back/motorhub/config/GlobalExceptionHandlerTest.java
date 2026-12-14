package com.back.motorhub.config;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {

    @Test
    void devuelve400ConElMensajeDeValidacion() {
        ResponseEntity<Map<String, String>> respuesta =
                new GlobalExceptionHandler().manejarValidacion(new IllegalArgumentException("Dato inválido"));

        assertEquals(400, respuesta.getStatusCode().value());
        assertEquals("Dato inválido", respuesta.getBody().get("error"));
    }
}

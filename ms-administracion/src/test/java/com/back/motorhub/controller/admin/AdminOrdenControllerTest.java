package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Orden;
import com.back.motorhub.service.OrdenService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminOrdenControllerTest {

    @Mock
    private OrdenService ordenService;

    @InjectMocks
    private AdminOrdenController controller;

    @Test
    void listaTodasLasOrdenes() {
        List<Orden> lista = List.of(new Orden());
        when(ordenService.obtenerTodas()).thenReturn(lista);
        assertSame(lista, controller.listar(null).getBody());
    }

    @Test
    void buscaPorNumeroEIdentificador() {
        Orden o = new Orden();
        when(ordenService.obtenerPorNumeroOrden("100")).thenReturn(o);
        when(ordenService.obtenerPorId(1L)).thenReturn(o);
        assertSame(o, controller.listar("100").getBody());
        assertSame(o, controller.obtenerPorNumero("100").getBody());
        assertSame(o, controller.obtenerPorId(1L).getBody());
    }

    @Test
    void devuelve404SiLaOrdenNoExiste() {
        assertEquals(404, controller.listar("x").getStatusCode().value());
        assertEquals(404, controller.obtenerPorNumero("x").getStatusCode().value());
        assertEquals(404, controller.obtenerPorId(9L).getStatusCode().value());
        assertEquals(404, controller.actualizar(9L, new Orden()).getStatusCode().value());
        assertEquals(404, controller.eliminar(9L).getStatusCode().value());
        assertEquals(404, controller.eliminarPorNumero("x").getStatusCode().value());
        assertEquals(404, controller.eliminarPorParametro("x").getStatusCode().value());
    }

    @Test
    void actualizaUnaOrden() {
        Orden o = new Orden();
        when(ordenService.actualizar(1L, o)).thenReturn(o);
        assertEquals(200, controller.actualizar(1L, o).getStatusCode().value());
    }

    @Test
    void eliminaPorIdentificadorYPorNumero() {
        when(ordenService.eliminar(1L)).thenReturn(true);
        when(ordenService.eliminarPorNumero("100")).thenReturn(true);
        assertEquals(200, controller.eliminar(1L).getStatusCode().value());
        assertEquals(200, controller.eliminarPorNumero("100").getStatusCode().value());
        assertEquals(200, controller.eliminarPorParametro("100").getStatusCode().value());
    }

}

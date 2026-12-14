package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Producto;
import com.back.motorhub.service.ProductoService;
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
class AdminProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private AdminProductoController controller;

    @Test
    void listarPasaLosFiltrosAlServicio() {
        List<Producto> lista = List.of(new Producto());
        when(productoService.obtenerTodos("filtro", 2L)).thenReturn(lista);
        assertSame(lista, controller.listar("filtro", 2L).getBody());
    }

    @Test
    void crearDevuelve201() {
        Producto p = new Producto();
        when(productoService.guardar(p)).thenReturn(p);
        assertEquals(201, controller.crear(p).getStatusCode().value());
    }

    @Test
    void obtieneYActualizaUnProducto() {
        Producto p = new Producto();
        when(productoService.obtenerPorId(1L)).thenReturn(p);
        when(productoService.actualizar(1L, p)).thenReturn(p);
        assertSame(p, controller.obtenerPorId(1L).getBody());
        assertEquals(200, controller.actualizar(1L, p).getStatusCode().value());
    }

    @Test
    void devuelve404SiElProductoNoExiste() {
        assertEquals(404, controller.obtenerPorId(9L).getStatusCode().value());
        assertEquals(404, controller.actualizar(9L, new Producto()).getStatusCode().value());
        assertEquals(404, controller.eliminar(9L).getStatusCode().value());
        verify(productoService, never()).eliminar(anyLong());
    }

    @Test
    void eliminaUnProducto() {
        when(productoService.obtenerPorId(1L)).thenReturn(new Producto());
        assertEquals(200, controller.eliminar(1L).getStatusCode().value());
        verify(productoService).eliminar(1L);
    }

    @Test
    void listaLosProductosCriticos() {
        List<Producto> criticos = List.of(new Producto());
        when(productoService.obtenerCriticos()).thenReturn(criticos);
        assertSame(criticos, controller.listarCriticos().getBody());
    }

}

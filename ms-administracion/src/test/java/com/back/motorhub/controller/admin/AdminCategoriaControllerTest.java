package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Categoria;
import com.back.motorhub.service.CategoriaService;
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
class AdminCategoriaControllerTest {

    @Mock
    private CategoriaService categoriaService;

    @InjectMocks
    private AdminCategoriaController controller;

    @Test
    void listarDevuelveLasCategorias() {
        List<Categoria> lista = List.of(new Categoria());
        when(categoriaService.obtenerTodas()).thenReturn(lista);
        assertSame(lista, controller.listar().getBody());
    }

    @Test
    void crearDevuelve201() {
        Categoria c = new Categoria();
        when(categoriaService.guardar(c)).thenReturn(c);
        assertEquals(201, controller.crear(c).getStatusCode().value());
    }

    @Test
    void buscaPorIdYPorNombre() {
        Categoria c = new Categoria();
        when(categoriaService.obtenerPorId(1L)).thenReturn(c);
        when(categoriaService.obtenerPorNombre("Frenos")).thenReturn(c);
        assertSame(c, controller.obtenerPorId(1L).getBody());
        assertSame(c, controller.obtenerPorNombre("Frenos").getBody());
    }

    @Test
    void devuelve404SiLaCategoriaNoExiste() {
        assertEquals(404, controller.obtenerPorId(9L).getStatusCode().value());
        assertEquals(404, controller.obtenerPorNombre("x").getStatusCode().value());
        assertEquals(404, controller.actualizar(9L, new Categoria()).getStatusCode().value());
        assertEquals(404, controller.actualizarPorNombre("x", new Categoria()).getStatusCode().value());
        assertEquals(404, controller.eliminar(9L).getStatusCode().value());
        assertEquals(404, controller.eliminarPorNombre("x").getStatusCode().value());
        verify(categoriaService, never()).eliminar(anyLong());
    }

    @Test
    void actualizaPorIdYPorNombre() {
        Categoria c = new Categoria();
        when(categoriaService.actualizar(1L, c)).thenReturn(c);
        when(categoriaService.actualizarPorNombre("Frenos", c)).thenReturn(c);
        assertEquals(200, controller.actualizar(1L, c).getStatusCode().value());
        assertEquals(200, controller.actualizarPorNombre("Frenos", c).getStatusCode().value());
    }

    @Test
    void eliminaPorIdYPorNombre() {
        when(categoriaService.obtenerPorId(1L)).thenReturn(new Categoria());
        when(categoriaService.eliminarPorNombre("Frenos")).thenReturn(true);
        assertEquals(200, controller.eliminar(1L).getStatusCode().value());
        assertEquals(200, controller.eliminarPorNombre("Frenos").getStatusCode().value());
        verify(categoriaService).eliminar(1L);
    }

}

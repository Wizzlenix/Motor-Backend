package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Orden;
import com.back.motorhub.model.Usuario;
import com.back.motorhub.service.OrdenService;
import com.back.motorhub.service.UsuarioService;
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
class AdminUsuarioControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @Mock
    private OrdenService ordenService;

    @InjectMocks
    private AdminUsuarioController controller;

    @Test
    void listarDevuelveLosUsuarios() {
        List<Usuario> lista = List.of(new Usuario());
        when(usuarioService.obtenerTodos()).thenReturn(lista);
        assertSame(lista, controller.listar().getBody());
    }

    @Test
    void crearDevuelve201() {
        Usuario u = new Usuario();
        when(usuarioService.registrar(u)).thenReturn(u);
        assertEquals(201, controller.crear(u).getStatusCode().value());
    }

    @Test
    void crearDevuelve400SiNoSeRegistra() {
        assertEquals(400, controller.crear(new Usuario()).getStatusCode().value());
    }

    @Test
    void obtieneYActualizaUnUsuario() {
        Usuario u = new Usuario();
        when(usuarioService.obtenerPorId(1L)).thenReturn(u);
        when(usuarioService.actualizar(1L, u)).thenReturn(u);
        assertSame(u, controller.obtenerPorId(1L).getBody());
        assertEquals(200, controller.actualizar(1L, u).getStatusCode().value());
    }

    @Test
    void devuelve404SiElUsuarioNoExiste() {
        assertEquals(404, controller.obtenerPorId(9L).getStatusCode().value());
        assertEquals(404, controller.actualizar(9L, new Usuario()).getStatusCode().value());
        assertEquals(404, controller.eliminar(9L).getStatusCode().value());
        verify(usuarioService, never()).eliminar(anyLong());
    }

    @Test
    void eliminaUnUsuario() {
        when(usuarioService.obtenerPorId(1L)).thenReturn(new Usuario());
        assertEquals(200, controller.eliminar(1L).getStatusCode().value());
        verify(usuarioService).eliminar(1L);
    }

    @Test
    void devuelveElHistorialDeCompras() {
        List<Orden> compras = List.of(new Orden());
        when(ordenService.obtenerPorUsuario(1L)).thenReturn(compras);
        assertSame(compras, controller.historialCompras(1L).getBody());
    }

}

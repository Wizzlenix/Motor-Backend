package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Blog;
import com.back.motorhub.service.BlogService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminBlogControllerTest {

    @Mock
    private BlogService blogService;

    @InjectMocks
    private AdminBlogController controller;

    @Test
    void testCrearBlogRetorna201() {
        Blog entrada = new Blog(null, "Cómo cuidar la batería", "Revisa los bornes y la carga periódicamente.", LocalDate.of(2026, 12, 13), "Equipo MotorHub", "/img/blog/blog-1.jpg");
        Blog guardado = new Blog(5L, "Cómo cuidar la batería", "Revisa los bornes y la carga periódicamente.", LocalDate.of(2026, 12, 13), "Equipo MotorHub", "/img/blog/blog-1.jpg");
        when(blogService.guardar(entrada)).thenReturn(guardado);

        ResponseEntity<Blog> response = controller.crear(entrada);

        assertEquals(201, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals(5L, response.getBody().getId());
    }

    @Test
    void testActualizarBlogRetorna200() {
        Blog datos = new Blog(null, "Nuevo", "Contenido", null, null, null);
        Blog guardado = new Blog(5L, "Nuevo", "Contenido", LocalDate.of(2026, 12, 13), "Equipo MotorHub", null);
        when(blogService.actualizar(5L, datos)).thenReturn(guardado);

        ResponseEntity<Blog> response = controller.actualizar(5L, datos);

        assertEquals(200, response.getStatusCode().value());
        assertSame(guardado, response.getBody());
    }

    @Test
    void testActualizarBlogInexistenteRetorna404() {
        Blog datos = new Blog(null, "Nuevo", "Contenido", null, null, null);
        when(blogService.actualizar(99L, datos)).thenReturn(null);

        assertEquals(404, controller.actualizar(99L, datos).getStatusCode().value());
    }

    @Test
    void testEliminarBlogExistenteRetorna200() {
        Blog existente = new Blog(5L, "Título", "Contenido", LocalDate.of(2026, 12, 13), "Equipo MotorHub", null);
        when(blogService.obtenerPorId(5L)).thenReturn(existente);

        ResponseEntity<?> response = controller.eliminar(5L);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(Map.of("exito", true, "mensaje", "Blog eliminado con éxito"), response.getBody());
        verify(blogService).eliminar(5L);
    }

    @Test
    void testEliminarBlogInexistenteRetorna404() {
        when(blogService.obtenerPorId(99L)).thenReturn(null);

        ResponseEntity<?> response = controller.eliminar(99L);

        assertEquals(404, response.getStatusCode().value());
        verify(blogService, never()).eliminar(any());
    }
}

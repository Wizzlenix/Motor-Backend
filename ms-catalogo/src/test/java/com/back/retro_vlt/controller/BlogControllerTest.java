package com.back.retro_vlt.controller;

import com.back.retro_vlt.model.Blog;
import com.back.retro_vlt.service.BlogService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BlogController.class)
class BlogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BlogService blogService;

    private Blog blog1;
    private Blog blog2;

    @BeforeEach
    void setUp() {
        blog1 = new Blog();
        blog1.setId(1L);
        blog1.setTitulo("Cómo elegir el aceite correcto para tu motor");
        blog1.setContenido("La viscosidad recomendada está en el manual del vehículo y conviene respetar los intervalos de cambio.");
        blog1.setFechaPublicacion(LocalDate.of(2024, 3, 15));
        blog1.setAutor("Equipo MotorHub");

        blog2 = new Blog();
        blog2.setId(2L);
        blog2.setTitulo("Guía rápida: cuándo cambiar tus neumáticos");
        blog2.setContenido("Una mantención preventiva reduce fallas inesperadas...");
        blog2.setFechaPublicacion(LocalDate.of(2024, 3, 20));
        blog2.setAutor("Staff Técnico");
    }

    @Test
    @DisplayName("Listado de artículos de blog activos (200 OK)")
    void testListarArticulosBlogActivos() throws Exception {
        when(blogService.obtenerTodos()).thenReturn(List.of(blog1, blog2));

        mockMvc.perform(get("/api/blogs")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].titulo").value("Cómo elegir el aceite correcto para tu motor"))
                .andExpect(jsonPath("$[1].titulo").value("Guía rápida: cuándo cambiar tus neumáticos"));
    }

    @Test
    @DisplayName("Obtención de artículo de blog por ID existente (200 OK)")
    void testObtenerArticuloBlogPorIdExistente() throws Exception {
        when(blogService.obtenerPorId(1L)).thenReturn(blog1);

        mockMvc.perform(get("/api/blogs/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.titulo").value("Cómo elegir el aceite correcto para tu motor"))
                .andExpect(jsonPath("$.autor").value("Equipo MotorHub"));
    }
}

package com.back.retro_vlt.controller;

import com.back.retro_vlt.model.Categoria;
import com.back.retro_vlt.model.Producto;
import com.back.retro_vlt.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoController.class)
class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductoService productoService;

    private Producto producto1;
    private Producto productoOferta;
    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria();
        categoria.setId(1L);
        categoria.setNombre("Frenos");
        categoria.setDescripcion("Pastillas, discos y líquidos de frenos");

        producto1 = new Producto();
        producto1.setId(1L);
        producto1.setCodigo("FRE-001");
        producto1.setNombre("Pastillas de Freno Cerámicas Delanteras");
        producto1.setDescripcion("Juego de pastillas cerámicas delanteras de frenado silencioso");
        producto1.setPrecio(89990.0);
        producto1.setStock(15);
        producto1.setStockCritico(5);
        producto1.setEsOferta(false);
        producto1.setCategoria(categoria);

        productoOferta = new Producto();
        productoOferta.setId(2L);
        productoOferta.setCodigo("MOT-002");
        productoOferta.setNombre("Kit de 4 Bujías de Iridio");
        productoOferta.setDescripcion("Juego de 4 bujías de iridio de larga duración");
        productoOferta.setPrecio(119990.0);
        productoOferta.setPrecioOferta(99990.0);
        productoOferta.setStock(8);
        productoOferta.setEsOferta(true);
        productoOferta.setCategoria(categoria);
    }

    @Test
    @DisplayName("Listado completo de productos activos (200 OK)")
    void testListadoCompletoProductosActivos() throws Exception {
        when(productoService.obtenerTodos(null, null)).thenReturn(List.of(producto1, productoOferta));

        mockMvc.perform(get("/api/productos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Pastillas de Freno Cerámicas Delanteras"))
                .andExpect(jsonPath("$[1].nombre").value("Kit de 4 Bujías de Iridio"));
    }

    @Test
    @DisplayName("Obtención de detalle de producto por ID existente (200 OK)")
    void testObtenerDetalleProductoPorIdExistente() throws Exception {
        when(productoService.obtenerPorId(1L)).thenReturn(producto1);

        mockMvc.perform(get("/api/productos/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.codigo").value("FRE-001"))
                .andExpect(jsonPath("$.nombre").value("Pastillas de Freno Cerámicas Delanteras"))
                .andExpect(jsonPath("$.precio").value(89990.0))
                .andExpect(jsonPath("$.stock").value(15));
    }
}

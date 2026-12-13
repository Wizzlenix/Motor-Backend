package com.back.motorhub.service;

import com.back.motorhub.model.Categoria;
import com.back.motorhub.model.Producto;
import com.back.motorhub.repository.CategoriaRepository;
import com.back.motorhub.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto producto;
    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria();
        categoria.setId(3L);
        categoria.setNombre("Frenos");

        producto = new Producto();
        producto.setId(9L);
        producto.setNombre("Pastillas de Freno Cerámicas Delanteras");
        producto.setPrecio(29990.0);
        producto.setStock(30);
        producto.setCategoria(categoria);
        producto.setEsOferta(false);
    }

    @Test
    @DisplayName("Obtener todos los productos sin filtros")
    void testObtenerTodosSinFiltros() {
        when(productoRepository.findAll()).thenReturn(List.of(producto));

        List<Producto> lista = productoService.obtenerTodos(null, null);

        assertNotNull(lista);
        assertEquals(1, lista.size());
        assertEquals("Pastillas de Freno Cerámicas Delanteras", lista.get(0).getNombre());
    }

    @Test
    @DisplayName("Obtener detalle de producto por ID existente")
    void testObtenerPorIdExistente() {
        when(productoRepository.findById(9L)).thenReturn(Optional.of(producto));

        Producto p = productoService.obtenerPorId(9L);

        assertNotNull(p);
        assertEquals(9L, p.getId());
    }
}

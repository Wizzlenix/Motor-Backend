package com.back.motorhub.service;

import com.back.motorhub.dto.MetricasDashboardDto;
import com.back.motorhub.model.Producto;
import com.back.motorhub.repository.OrdenRepository;
import com.back.motorhub.repository.ProductoRepository;
import com.back.motorhub.repository.UsuarioRepository;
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
class DashboardServiceTest {

    @Mock
    private OrdenRepository ordenRepository;

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private DashboardService dashboardService;

    @Test
    void calculaLasMetricas() {
        Producto a = new Producto();
        a.setStock(4);
        Producto b = new Producto();
        b.setStock(6);
        when(ordenRepository.count()).thenReturn(3L);
        when(ordenRepository.sumTotalIngresos()).thenReturn(15000.0);
        when(usuarioRepository.count()).thenReturn(2L);
        when(productoRepository.findAll()).thenReturn(List.of(a, b));
        when(productoRepository.findProductosCriticos()).thenReturn(List.of(a));
        
        MetricasDashboardDto m = dashboardService.obtenerMetricas();
        
        assertEquals(3.0, m.getTotalCompras());
        assertEquals(15000.0, m.getIngresosTotales());
        assertEquals(2.0, m.getProductosInventario());
        assertEquals(10.0, m.getStockTotalUnidades());
        assertEquals(2.0, m.getUsuariosRegistrados());
        assertEquals(1.0, m.getProductosCriticosAlerta());
    }

    @Test
    void usaCeroCuandoNoHayIngresos() {
        when(ordenRepository.sumTotalIngresos()).thenReturn(null);
        assertEquals(0.0, dashboardService.obtenerMetricas().getIngresosTotales());
    }

}

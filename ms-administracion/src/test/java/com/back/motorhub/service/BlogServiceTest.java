package com.back.motorhub.service;

import com.back.motorhub.model.Blog;
import com.back.motorhub.repository.BlogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BlogServiceTest {

    @Mock
    private BlogRepository blogRepository;

    @InjectMocks
    private BlogService blogService;

    private Blog blog(String titulo, String contenido) {
        Blog b = new Blog();
        b.setTitulo(titulo);
        b.setContenido(contenido);
        return b;
    }

    @Test
    void noGuardaBlogSinTitulo() {
        assertThrows(IllegalArgumentException.class, () -> blogService.guardar(blog(" ", "Contenido válido")));
        verify(blogRepository, never()).save(any());
    }

    @Test
    void noGuardaBlogSinContenido() {
        assertThrows(IllegalArgumentException.class, () -> blogService.guardar(blog("Título válido", " ")));
        verify(blogRepository, never()).save(any());
    }

    @Test
    void guardaBlogValidoConValoresPorDefecto() {
        when(blogRepository.save(any(Blog.class))).thenAnswer(inv -> inv.getArgument(0));
        Blog guardado = blogService.guardar(blog(" Mantención 10.000 km ", " Revisar aceite y frenos "));
        assertEquals("Mantención 10.000 km", guardado.getTitulo());
        assertEquals("Revisar aceite y frenos", guardado.getContenido());
        assertEquals("Equipo MotorHub", guardado.getAutor());
        assertEquals(LocalDate.now(), guardado.getFechaPublicacion());
    }

    @Test
    void actualizaUnBlogExistente() {
        Blog existente = blog("Antiguo", "Texto antiguo");
        existente.setId(5L);
        existente.setAutor("Ana");
        when(blogRepository.findById(5L)).thenReturn(java.util.Optional.of(existente));
        when(blogRepository.save(any(Blog.class))).thenAnswer(inv -> inv.getArgument(0));

        Blog actualizado = blogService.actualizar(5L, blog(" Nuevo ", " Texto nuevo "));

        assertEquals(5L, actualizado.getId());
        assertEquals("Nuevo", actualizado.getTitulo());
        assertEquals("Texto nuevo", actualizado.getContenido());
        assertEquals("Ana", actualizado.getAutor());
    }

    @Test
    void noActualizaUnBlogInexistente() {
        when(blogRepository.findById(99L)).thenReturn(java.util.Optional.empty());
        assertNull(blogService.actualizar(99L, blog("Título", "Contenido")));
        verify(blogRepository, never()).save(any());
    }

    @Test
    void eliminaBlogPorId() {
        blogService.eliminar(5L);
        verify(blogRepository).deleteById(5L);
    }
}

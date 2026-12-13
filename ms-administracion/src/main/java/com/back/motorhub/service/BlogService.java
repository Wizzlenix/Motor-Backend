package com.back.motorhub.service;

import com.back.motorhub.model.Blog;
import com.back.motorhub.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    public Blog obtenerPorId(Long id) {
        return blogRepository.findById(id).orElse(null);
    }

    public Blog guardar(Blog blog) {
        validar(blog);
        blog.setId(null);
        blog.setTitulo(blog.getTitulo().trim());
        blog.setContenido(blog.getContenido().trim());
        if (blog.getFechaPublicacion() == null) {
            blog.setFechaPublicacion(LocalDate.now());
        }
        if (blog.getAutor() == null || blog.getAutor().isBlank()) {
            blog.setAutor("Equipo MotorHub");
        } else {
            blog.setAutor(blog.getAutor().trim());
        }
        if (blog.getImagenUrl() != null) {
            blog.setImagenUrl(blog.getImagenUrl().isBlank() ? null : blog.getImagenUrl().trim());
        }
        return blogRepository.save(blog);
    }

    public void eliminar(Long id) {
        blogRepository.deleteById(id);
    }

    private void validar(Blog blog) {
        if (blog == null || blog.getTitulo() == null || blog.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título del blog es obligatorio");
        }
        if (blog.getContenido() == null || blog.getContenido().isBlank()) {
            throw new IllegalArgumentException("El contenido del blog es obligatorio");
        }
    }
}

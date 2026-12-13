package com.back.motorhub.service;

import com.back.motorhub.model.Blog;
import com.back.motorhub.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    public List<Blog> obtenerTodos() {
        return blogRepository.findAllByOrderByFechaPublicacionDesc();
    }

    public Blog obtenerPorId(Long id) {
        return blogRepository.findById(id).orElse(null);
    }
}

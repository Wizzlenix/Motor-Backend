package com.back.motorhub.controller;

import com.back.motorhub.model.Blog;
import com.back.motorhub.service.BlogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = "*")
@Tag(name = "Tienda - Blogs", description = "Endpoints de artículos de noticias, publicaciones y novedades")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @GetMapping
    @Operation(
        summary = "Listar todas las entradas de blog",
        description = "Retorna el listado completo de artículos, noticias y guías publicados en el blog de MotorHub para visualización pública."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista de entradas de blog obtenida exitosamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = Blog.class)),
                examples = @ExampleObject(
                    name = "ListadoBlogsEjemplo",
                    summary = "Ejemplo de lista con entradas de blog",
                    value = "[{\"id\":1,\"titulo\":\"Cómo elegir el aceite correcto para tu motor\",\"contenido\":\"La viscosidad recomendada está en el manual del vehículo y conviene respetar los intervalos de cambio.\",\"fechaPublicacion\":\"2026-11-09\",\"autor\":\"Equipo MotorHub\",\"imagenUrl\":\"/img/blog/blog-2.jpg\"},{\"id\":2,\"titulo\":\"Guía rápida: cuándo cambiar tus neumáticos\",\"contenido\":\"Una mantención preventiva cada 10.000 km reduce fallas inesperadas y cuida el valor de tu auto...\",\"fechaPublicacion\":\"2026-11-16\",\"autor\":\"Equipo MotorHub\",\"imagenUrl\":\"/img/blog/blog-3.jpg\"}]"
                )
            )
        )
    })
    public ResponseEntity<List<Blog>> listar() {
        return ResponseEntity.ok(blogService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Ver detalle de una entrada de blog",
        description = "Obtiene los detalles completos de una entrada o artículo específico del blog mediante su ID único."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Entrada de blog encontrada exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Blog.class),
                examples = @ExampleObject(
                    name = "DetalleBlogEjemplo",
                    summary = "Ejemplo de artículo de blog",
                    value = "{\"id\":1,\"titulo\":\"Cómo elegir el aceite correcto para tu motor\",\"contenido\":\"La viscosidad recomendada está en el manual del vehículo y conviene respetar los intervalos de cambio.\",\"fechaPublicacion\":\"2026-11-09\",\"autor\":\"Equipo MotorHub\",\"imagenUrl\":\"/img/blog/blog-2.jpg\"}"
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "No se encontró ninguna entrada de blog con el ID especificado",
            content = @Content
        )
    })
    public ResponseEntity<Blog> obtenerPorId(
            @Parameter(description = "Identificador único de la publicación de blog (ej: 1)", example = "1", required = true)
            @PathVariable Long id) {
        Blog b = blogService.obtenerPorId(id);
        if (b == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(b);
    }
}

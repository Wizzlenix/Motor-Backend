package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Blog;
import com.back.motorhub.service.BlogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/blogs")
@Tag(name = "Admin - Blogs", description = "Creación, edición y eliminación de artículos del blog para administradores")
public class AdminBlogController {

    @Autowired
    private BlogService blogService;

    @PostMapping
    @Operation(summary = "Crear nueva entrada de blog (CREATE)", description = "Crea y publica un nuevo artículo en el blog de MotorHub.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Blog creado exitosamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Blog.class),
                            examples = @ExampleObject(name = "Blog Creado", value = "{\n  \"id\": 5,\n  \"titulo\": \"Cómo preparar tu auto para el invierno\",\n  \"contenido\": \"Antes de las bajas temperaturas conviene revisar la batería, el nivel de anticongelante, las plumillas y la presión de los neumáticos.\",\n  \"fechaPublicacion\": \"2026-12-13\",\n  \"autor\": \"Equipo MotorHub\",\n  \"imagenUrl\": \"/img/blog/blog-1.jpg\"\n}"))),
            @ApiResponse(responseCode = "400", description = "Datos del blog inválidos")
    })
    public ResponseEntity<Blog> crear(
            @RequestBody(description = "Datos de la nueva entrada de blog a publicar", required = true,
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Blog.class),
                            examples = @ExampleObject(name = "Ejemplo Crear Blog", value = "{\n  \"titulo\": \"Cómo preparar tu auto para el invierno\",\n  \"contenido\": \"Antes de las bajas temperaturas conviene revisar la batería, el nivel de anticongelante, las plumillas y la presión de los neumáticos.\",\n  \"fechaPublicacion\": \"2026-12-13\",\n  \"autor\": \"Equipo MotorHub\",\n  \"imagenUrl\": \"/img/blog/blog-1.jpg\"\n}")))
            @org.springframework.web.bind.annotation.RequestBody Blog blog) {
        Blog nuevo = blogService.guardar(blog);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar entrada de blog por ID (UPDATE)", description = "Actualiza un artículo existente del blog.")
    public ResponseEntity<Blog> actualizar(
            @PathVariable Long id,
            @org.springframework.web.bind.annotation.RequestBody Blog blog) {
        Blog actualizado = blogService.actualizar(id, blog);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar entrada de blog por ID (DELETE)", description = "Elimina permanentemente un artículo del blog según su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Blog eliminado con éxito",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(name = "Respuesta Eliminación", value = "{\n  \"exito\": true,\n  \"mensaje\": \"Blog eliminado con éxito\"\n}"))),
            @ApiResponse(responseCode = "404", description = "Blog no encontrado")
    })
    public ResponseEntity<?> eliminar(
            @Parameter(description = "ID numérico del blog a eliminar", example = "5", required = true)
            @PathVariable Long id) {
        Blog b = blogService.obtenerPorId(id);
        if (b == null) {
            return ResponseEntity.notFound().build();
        }
        blogService.eliminar(id);
        return ResponseEntity.ok(Map.of("exito", true, "mensaje", "Blog eliminado con éxito"));
    }
}

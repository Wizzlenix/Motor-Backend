package com.back.motorhub.controller.admin;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/imagenes")
@Tag(name = "Admin - Imágenes", description = "Carga de imágenes para los productos")
public class AdminImagenController {

    private static final Map<String, String> EXTENSIONES = Map.of(
            "image/jpeg", ".jpg",
            "image/png", ".png",
            "image/webp", ".webp",
            "image/gif", ".gif");

    private final Path carpeta;

    public AdminImagenController(@Value("${app.uploads.dir:uploads}") String directorio) {
        this.carpeta = Paths.get(directorio, "productos").toAbsolutePath().normalize();
    }

    @PostMapping(consumes = "multipart/form-data")
    @Operation(summary = "Subir imagen de producto", description = "Guarda una imagen JPG, PNG, WEBP o GIF y devuelve su URL pública.")
    public ResponseEntity<?> subir(@RequestParam("archivo") MultipartFile archivo) throws IOException {
        if (archivo.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "El archivo está vacío"));
        }

        String tipo = archivo.getContentType();
        String extension = tipo == null ? null : EXTENSIONES.get(tipo);
        if (extension == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Formato no permitido. Usa JPG, PNG, WEBP o GIF"));
        }

        Files.createDirectories(carpeta);
        String nombre = UUID.randomUUID() + extension;
        archivo.transferTo(carpeta.resolve(nombre));

        String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/productos/")
                .path(nombre)
                .toUriString();
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("url", url));
    }
}

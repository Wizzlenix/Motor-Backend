package com.back.motorhub.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "blogs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa una entrada del blog de MotorHub")
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único autoincremental del blog", example = "5", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(nullable = false, length = 150)
    @Schema(description = "Título principal de la entrada de blog", example = "Cómo preparar tu auto para el invierno", requiredMode = Schema.RequiredMode.REQUIRED)
    private String titulo;

    @Column(length = 2000, nullable = false)
    @Schema(description = "Contenido completo del artículo de blog", example = "Antes de las bajas temperaturas conviene revisar la batería, el nivel de anticongelante, las plumillas y la presión de los neumáticos.", requiredMode = Schema.RequiredMode.REQUIRED)
    private String contenido;

    @Column(name = "fecha_publicacion")
    @Schema(description = "Fecha de publicación del artículo (formato YYYY-MM-DD)", example = "2026-12-13")
    private LocalDate fechaPublicacion;

    @Column(length = 80)
    @Schema(description = "Nombre del autor de la publicación", example = "Equipo MotorHub")
    private String autor;

    @Column(name = "imagen_url", length = 255)
    @Schema(description = "URL de la imagen destacada del artículo", example = "/img/blog/blog-1.jpg")
    private String imagenUrl;
}

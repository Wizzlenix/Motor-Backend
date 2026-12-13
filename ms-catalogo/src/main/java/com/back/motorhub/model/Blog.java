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
@Schema(description = "Entidad que representa un artículo informativo, publicación o noticia en el blog de MotorHub")
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único autoincremental de la entrada de blog", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(nullable = false, length = 150)
    @Schema(description = "Título principal del artículo de blog", example = "Cómo elegir el aceite correcto para tu motor", requiredMode = Schema.RequiredMode.REQUIRED)
    private String titulo;

    @Column(length = 2000, nullable = false)
    @Schema(description = "Contenido completo o cuerpo del artículo de blog", example = "La viscosidad recomendada está en el manual del vehículo y conviene respetar los intervalos de cambio.", requiredMode = Schema.RequiredMode.REQUIRED)
    private String contenido;

    @Column(name = "fecha_publicacion")
    @Schema(description = "Fecha de publicación del artículo (formato YYYY-MM-DD)", example = "2026-11-09")
    private LocalDate fechaPublicacion;

    @Column(length = 80)
    @Schema(description = "Nombre del autor o redactor del artículo", example = "Equipo MotorHub")
    private String autor;

    @Column(name = "imagen_url", length = 255)
    @Schema(description = "URL de la imagen destacada o cabecera del artículo", example = "/img/blog/blog-2.jpg")
    private String imagenUrl;
}

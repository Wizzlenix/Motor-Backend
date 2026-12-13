package com.back.motorhub.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa un producto del catálogo disponible en la tienda")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único autoincremental del producto", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(length = 50)
    @Schema(description = "Código SKU único o referencia comercial del producto", example = "FRE-001")
    private String codigo;

    @Column(nullable = false, length = 100)
    @Schema(description = "Nombre comercial del producto", example = "Pastillas de Freno Cerámicas Delanteras", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @Column(length = 1000)
    @Schema(description = "Descripción detallada del estado físico, compatibilidad y especificaciones", example = "Juego de pastillas cerámicas delanteras de frenado silencioso, bajo polvo y excelente respuesta en seco y mojado.")
    private String descripcion;

    @Column(nullable = false)
    @Schema(description = "Precio regular de venta en pesos chilenos (CLP)", example = "29990.0", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double precio;

    @Column(nullable = false)
    @Schema(description = "Cantidad total de unidades disponibles en stock", example = "30", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @Column(name = "stock_critico", nullable = false)
    @Schema(description = "Umbral mínimo de unidades antes de considerarse stock crítico para reposición", example = "8")
    private Integer stockCritico = 5;

    @Column(name = "es_oferta")
    @Schema(description = "Indica si el producto está actualmente con descuento u oferta promocional", example = "true")
    private Boolean esOferta = false;

    @Column(name = "precio_oferta")
    @Schema(description = "Precio rebajado especial aplicable durante la oferta en CLP", example = "24990.0")
    private Double precioOferta;

    @Column(name = "imagen_url", length = 255)
    @Schema(description = "URL de la fotografía principal del producto", example = "/img/productos/FRE-001.jpg")
    private String imagenUrl;

    @Column(name = "img2", length = 255)
    @Schema(description = "URL de fotografía secundaria o ángulo lateral del producto", example = "/img/productos/FRE-002.jpg")
    private String img2;

    @Column(name = "img3", length = 255)
    @Schema(description = "URL de fotografía terciaria o detalle del producto", example = "/img/productos/FRE-003.jpg")
    private String img3;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categoria_id")
    @Schema(description = "Categoría a la que pertenece el producto")
    private Categoria categoria;

    public String getImg() {
        return imagenUrl;
    }

    public void setImg(String img) {
        this.imagenUrl = img;
    }

    public String getDesc() {
        return descripcion;
    }

    public void setDesc(String desc) {
        this.descripcion = desc;
    }

    public Boolean getOferta() {
        return esOferta;
    }

    public void setOferta(Boolean oferta) {
        this.esOferta = oferta;
    }
}

package com.back.motorhub.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(
    description = "Representación de un ítem en el carrito de compras del usuario",
    example = "{\n" +
              "  \"id\": 1,\n" +
              "  \"productoId\": 25,\n" +
              "  \"nombre\": \"Aceite Sintético 5W-30 4L\",\n" +
              "  \"precio\": 27990.0,\n" +
              "  \"cantidad\": 2,\n" +
              "  \"imagenUrl\": \"/img/productos/ACE-001.jpg\",\n" +
              "  \"img\": \"/img/productos/ACE-001.jpg\",\n" +
              "  \"subtotal\": 55980.0\n" +
              "}"
)
public class CarritoItemDto {

    @Schema(description = "Identificador único del registro de carrito", example = "1")
    private Long id;

    @Schema(description = "Identificador del producto en el catálogo", example = "25")
    private Long productoId;

    @Schema(description = "Nombre descriptivo del producto", example = "Aceite Sintético 5W-30 4L")
    private String nombre;

    @Schema(description = "Precio unitario vigente (aplica oferta si corresponde)", example = "27990.0")
    private Double precio;

    @Schema(description = "Cantidad de unidades en el carrito", example = "2")
    private Integer cantidad;

    @Schema(description = "URL de la imagen del producto", example = "/img/productos/ACE-001.jpg")
    private String imagenUrl;

    @Schema(description = "Alias de imagenUrl para compatibilidad directa con el frontend", example = "/img/productos/ACE-001.jpg")
    private String img;

    @Schema(description = "Subtotal calculado para el ítem (precio * cantidad)", example = "55980.0")
    private Double subtotal;
}

package com.back.motorhub.controller.admin;

import com.back.motorhub.model.Producto;
import com.back.motorhub.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/productos")
@Tag(name = "Admin - Productos (CRUD & Críticos)", description = "CRUD completo y gestión de inventario/alertas de stock para administradores")
public class AdminProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    @Operation(summary = "Listar todos los productos", description = "Retorna el catálogo completo para el panel administrativo, con filtros opcionales por texto (nombre) y por categoría.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Catálogo de productos obtenido exitosamente",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Producto.class)),
                            examples = @ExampleObject(name = "Lista de Productos", value = "[\n  {\n    \"id\": 9,\n    \"codigo\": \"FRE-001\",\n    \"nombre\": \"Pastillas de Freno Cerámicas Delanteras\",\n    \"descripcion\": \"Juego de pastillas cerámicas delanteras de frenado silencioso, bajo polvo y excelente respuesta en seco y mojado.\",\n    \"precio\": 29990.0,\n    \"stock\": 30,\n    \"stockCritico\": 8,\n    \"esOferta\": true,\n    \"precioOferta\": 24990.0,\n    \"imagenUrl\": \"/img/productos/FRE-001.jpg\",\n    \"categoria\": {\n      \"id\": 3,\n      \"nombre\": \"Frenos\"\n    }\n  },\n  {\n    \"id\": 25,\n    \"codigo\": \"ACE-001\",\n    \"nombre\": \"Aceite Sintético 5W-30 4L\",\n    \"descripcion\": \"Aceite 100% sintético 5W-30 que protege el motor en frío y en calor y extiende los intervalos de cambio. Envase de 4 litros.\",\n    \"precio\": 32990.0,\n    \"stock\": 45,\n    \"stockCritico\": 10,\n    \"esOferta\": true,\n    \"precioOferta\": 27990.0,\n    \"imagenUrl\": \"/img/productos/ACE-001.jpg\",\n    \"categoria\": {\n      \"id\": 7,\n      \"nombre\": \"Aceites y Fluidos\"\n    }\n  }\n]")))
    })
    public ResponseEntity<List<Producto>> listar(
            @Parameter(description = "Texto para buscar productos por nombre", example = "Pastillas de Freno")
            @RequestParam(required = false) String buscar,
            @Parameter(description = "ID numérico de categoría para filtrar productos", example = "3")
            @RequestParam(required = false) Long categoria) {
        return ResponseEntity.ok(productoService.obtenerTodos(buscar, categoria));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo producto (CREATE)", description = "Crea un nuevo producto en el catálogo definiendo código, precios, stock, umbral crítico y categoría.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto creado exitosamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Producto.class),
                            examples = @ExampleObject(name = "Producto Creado", value = "{\n  \"id\": 18,\n  \"codigo\": \"NEU-002\",\n  \"nombre\": \"Neumático 205/55 R16 All-Season\",\n  \"descripcion\": \"Neumático para todas las estaciones con dibujo optimizado para mojado y larga duración.\",\n  \"precio\": 69990.0,\n  \"stock\": 24,\n  \"stockCritico\": 6,\n  \"esOferta\": true,\n  \"precioOferta\": 59990.0,\n  \"imagenUrl\": \"/img/productos/NEU-002.jpg\",\n  \"img2\": null,\n  \"img3\": null,\n  \"categoria\": {\n    \"id\": 5,\n    \"nombre\": \"Neumáticos\"\n  }\n}"))),
            @ApiResponse(responseCode = "400", description = "Datos del producto inválidos")
    })
    public ResponseEntity<Producto> crear(
            @RequestBody(description = "Datos del producto a registrar (listo para Try it out)", required = true,
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Producto.class),
                            examples = @ExampleObject(name = "Ejemplo Crear Producto", value = "{\n  \"codigo\": \"NEU-002\",\n  \"nombre\": \"Neumático 205/55 R16 All-Season\",\n  \"descripcion\": \"Neumático para todas las estaciones con dibujo optimizado para mojado y larga duración.\",\n  \"precio\": 69990.0,\n  \"stock\": 24,\n  \"stockCritico\": 6,\n  \"esOferta\": true,\n  \"precioOferta\": 59990.0,\n  \"imagenUrl\": \"/img/productos/NEU-002.jpg\",\n  \"categoria\": {\n    \"id\": 5\n  }\n}")))
            @org.springframework.web.bind.annotation.RequestBody Producto producto) {
        Producto nuevo = productoService.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Mostrar detalle de producto para vista admin", description = "Retorna la información completa de un producto por su ID único.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Producto.class),
                            examples = @ExampleObject(name = "Detalle Producto", value = "{\n  \"id\": 9,\n  \"codigo\": \"FRE-001\",\n  \"nombre\": \"Pastillas de Freno Cerámicas Delanteras\",\n  \"descripcion\": \"Juego de pastillas cerámicas delanteras de frenado silencioso, bajo polvo y excelente respuesta en seco y mojado.\",\n  \"precio\": 29990.0,\n  \"stock\": 30,\n  \"stockCritico\": 8,\n  \"esOferta\": true,\n  \"precioOferta\": 24990.0,\n  \"imagenUrl\": \"/img/productos/FRE-001.jpg\",\n  \"categoria\": {\n    \"id\": 3,\n    \"nombre\": \"Frenos\"\n  }\n}"))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Producto> obtenerPorId(
            @Parameter(description = "ID numérico del producto", example = "9", required = true)
            @PathVariable Long id) {
        Producto p = productoService.obtenerPorId(id);
        if (p == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto existente (UPDATE)", description = "Actualiza todos los campos de un producto: nombre, descripción, precios, existencias de inventario e imágenes.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Producto.class),
                            examples = @ExampleObject(name = "Producto Actualizado", value = "{\n  \"id\": 9,\n  \"codigo\": \"FRE-001\",\n  \"nombre\": \"Pastillas de Freno Cerámicas Delanteras Pro\",\n  \"descripcion\": \"Juego de pastillas cerámicas de alto rendimiento y baja sonoridad para eje delantero.\",\n  \"precio\": 34990.0,\n  \"stock\": 25,\n  \"stockCritico\": 8,\n  \"esOferta\": true,\n  \"precioOferta\": 28990.0,\n  \"imagenUrl\": \"/img/productos/FRE-001.jpg\",\n  \"categoria\": {\n    \"id\": 3\n  }\n}"))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado para actualizar")
    })
    public ResponseEntity<?> actualizar(
            @Parameter(description = "ID del producto a editar", example = "9", required = true)
            @PathVariable Long id,
            @RequestBody(description = "Datos modificados del producto", required = true,
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Producto.class),
                            examples = @ExampleObject(name = "Ejemplo Actualizar Producto", value = "{\n  \"codigo\": \"FRE-001\",\n  \"nombre\": \"Pastillas de Freno Cerámicas Delanteras Pro\",\n  \"descripcion\": \"Juego de pastillas cerámicas de alto rendimiento y baja sonoridad para eje delantero.\",\n  \"precio\": 34990.0,\n  \"stock\": 25,\n  \"stockCritico\": 8,\n  \"esOferta\": true,\n  \"precioOferta\": 28990.0,\n  \"imagenUrl\": \"/img/productos/FRE-001.jpg\",\n  \"categoria\": {\n    \"id\": 3\n  }\n}")))
            @org.springframework.web.bind.annotation.RequestBody Producto producto) {
        Producto actualizado = productoService.actualizar(id, producto);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto (DELETE)", description = "Elimina permanentemente un producto del catálogo por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto eliminado con éxito",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(name = "Respuesta Eliminación", value = "{\n  \"exito\": true,\n  \"mensaje\": \"Producto eliminado con éxito\"\n}"))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<?> eliminar(
            @Parameter(description = "ID del producto a eliminar", example = "8", required = true)
            @PathVariable Long id) {
        Producto p = productoService.obtenerPorId(id);
        if (p == null) {
            return ResponseEntity.notFound().build();
        }
        productoService.eliminar(id);
        return ResponseEntity.ok(Map.of("exito", true, "mensaje", "Producto eliminado con éxito"));
    }

    @GetMapping("/criticos")
    @Operation(summary = "Listar productos con stock crítico (stock <= stock_critico)", description = "Retorna todos los productos cuyo inventario actual está en o por debajo del umbral crítico configurado, requiriendo reposición inmediata.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado de productos con stock crítico",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Producto.class)),
                            examples = @ExampleObject(name = "Productos Criticos", value = "[\n  {\n    \"id\": 1,\n    \"codigo\": \"ELE-001\",\n    \"nombre\": \"Batería Automotriz 12V 60Ah\",\n    \"precio\": 79990.0,\n    \"stock\": 2,\n    \"stockCritico\": 3,\n    \"esOferta\": false,\n    \"precioOferta\": null\n  },\n  {\n    \"id\": 6,\n    \"codigo\": \"MOT-002\",\n    \"nombre\": \"Kit de 4 Bujías de Iridio\",\n    \"precio\": 28990.0,\n    \"stock\": 5,\n    \"stockCritico\": 10,\n    \"esOferta\": true,\n    \"precioOferta\": 24990.0\n  },\n  {\n    \"id\": 9,\n    \"codigo\": \"FRE-001\",\n    \"nombre\": \"Pastillas de Freno Cerámicas Delanteras\",\n    \"precio\": 29990.0,\n    \"stock\": 4,\n    \"stockCritico\": 8,\n    \"esOferta\": true,\n    \"precioOferta\": 24990.0\n  },\n  {\n    \"id\": 22,\n    \"codigo\": \"ILU-002\",\n    \"nombre\": \"Faro Delantero Derecho\",\n    \"precio\": 89990.0,\n    \"stock\": 2,\n    \"stockCritico\": 2,\n    \"esOferta\": false,\n    \"precioOferta\": null\n  }\n]")))
    })
    public ResponseEntity<List<Producto>> listarCriticos() {
        return ResponseEntity.ok(productoService.obtenerCriticos());
    }
}

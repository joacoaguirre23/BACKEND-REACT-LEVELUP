package com.backend.cartapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

import com.backend.cartapp.services.ProductService;
import com.backend.cartapp.models.entities.Product;
import com.backend.cartapp.models.dto.ProductRequest;

// Swagger imports
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController // Indica que esta clase es un controlador REST (maneja solicitudes HTTP)
@CrossOrigin(origins = "http://localhost:5173") // Permite peticiones desde tu frontend en Vite
public class ProductController {

    @Autowired
    private ProductService service; 
    // Inyección automática del servicio que maneja la lógica de negocio de los productos

    
    //  ENDPOINT: Obtener todos los productos
    //  Método GET → /products
    @Operation(
        summary = "Obtener la lista de productos",
        description = "Retorna todos los productos almacenados en la base de datos."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista de productos obtenida correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Product.class)
            )
        )
    })
    @GetMapping("/products")
    public List<Product> list() {
        // Devuelve la lista de productos obtenidos desde el servicio
        return service.findAll();
    }


    //  ENDPOINT: Crear un nuevo producto
    //  Método POST → /products
    @Operation(
        summary = "Crear un nuevo producto",
        description = "Recibe un objeto ProductRequest y crea un producto en la base de datos."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Producto creado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Product.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Petición inválida",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(value = "\"Error: faltan campos obligatorios\"")
                }
            )
        )
    })
    @PostMapping("/products")
    public ResponseEntity<?> create(@RequestBody ProductRequest request){

        try{

            // Se crea una nueva instancia de Product (entidad)
            Product p = new Product();

            // Se asignan los valores del DTO (request) a la entidad Product
            // Esto asegura que el backend reciba correctamente
            // todos los campos que el frontend envía.

            p.setCode(request.getCode());
            p.setCategory(request.getCategory());
            p.setName(request.getName());
            p.setDescription(request.getDescription());
            p.setDistributor(request.getDistributor());
            p.setManufacturer(request.getManufacturer());
            p.setImg(request.getImg());
            p.setPrice(request.getPrice());

            // Guarda el nuevo producto usando el servicio
            Product savedProduct = service.save(p);

            // Retorna una respuesta HTTP 201 (CREATED)
            // junto con el producto creado
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedProduct);

        } catch(Exception e) {

            // Si ocurre un error, se devuelve una respuesta 400 (BAD REQUEST)
            // junto con el mensaje del error
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    //  ENDPOINT: Actualizar un producto por ID
    //  Método PUT → /products/{id}
    @Operation(
        summary = "Actualizar producto",
        description = "Modifica un producto existente según su ID."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Producto actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(value = "\"Producto 'Catan' actualizado correctamente.\"")
                }
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(value = "\"No existe un producto con el ID: 10\"")
                }
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Error al actualizar el producto",
            content = @Content(
                mediaType = "application/json"
            )
        )
    })
    @PutMapping("/products/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProductRequest request) {

        try {
            // Buscar producto
            Product existing = service.findById(id);

            if (existing == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("No existe un producto con el ID: " + id);
            }

            // Actualizar datos
            existing.setCode(request.getCode());
            existing.setCategory(request.getCategory());
            existing.setName(request.getName());
            existing.setDescription(request.getDescription());
            existing.setDistributor(request.getDistributor());
            existing.setManufacturer(request.getManufacturer());
            existing.setImg(request.getImg());
            existing.setPrice(request.getPrice());

            // Guardar cambios
            Product updated = service.save(existing);


            // Mensaje de ÉXITO
            return ResponseEntity.ok(
                    "✅ Producto '" + updated.getName() + "' actualizado correctamente."
            );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al actualizar: " + e.getMessage());
        }
    }

    //  ENDPOINT: Eliminar un producto por ID
    //  Método DELETE → /products/{id}
    @Operation(
        summary = "Eliminar producto",
        description = "Elimina un producto existente según su ID."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Producto eliminado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(value = "\"Producto eliminado correctamente. ID: 5\"")
                }
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(value = "\"No existe un producto con el ID: 5\"")
                }
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Error al eliminar el producto",
            content = @Content(
                mediaType = "application/json"
            )
        )
    })
    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        try {
            Product existing = service.findById(id);

            if (existing == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("No existe un producto con el ID: " + id);
            }

            service.deleteById(id);

            // Mensaje de ÉXITO
            return ResponseEntity.ok(
                    "Producto eliminado correctamente. ID: " + id
            );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al eliminar: " + e.getMessage());
        }
    }

}

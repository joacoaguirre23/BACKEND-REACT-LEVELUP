package com.backend.cartapp.services;

import java.util.List;
import com.backend.cartapp.models.entities.Product;

// Esta interfaz define el contrato del servicio de productos.
// En Spring, es una buena práctica separar:
//  - la lógica de negocio (Service)
//  - del acceso a datos (Repository)
//  - y del controlador (Controller)
//
// Aquí declaramos SOLO los métodos que deben implementarse.
// La implementación real se encuentra en ProductServiceImpl.
public interface ProductService {

    // Retorna una lista con todos los productos almacenados en la base de datos.
    // Este método es llamado desde el controlador cuando se ejecuta GET /products
    List<Product> findAll();

    // Guarda un nuevo producto o actualiza uno existente.
    // Es utilizado en POST /products, enviando un Product ya preparado desde el controlador.
    Product save(Product product);

    Product findById(Long id);

    void deleteById(Long id);
}

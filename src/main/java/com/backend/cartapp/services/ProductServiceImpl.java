package com.backend.cartapp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.cartapp.repositories.ProductRepository;
import com.backend.cartapp.models.entities.Product;

@Service
// @Service indica que esta clase contiene la lógica de negocio
// relacionada con los productos. Spring la detecta automáticamente
// y la registra como un componente del contexto.
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;
    // Inyección del repositorio que maneja el acceso a datos.
    // El repositorio es el encargado de comunicarse con la base de datos
    // usando JPA.


    @Override
    @Transactional(readOnly = true)
    // @Transactional(readOnly = true) indica que este método solo realiza consultas,
    // optimizando la interacción con la base de datos.
    public List<Product> findAll() {

        // findAll() retorna todos los productos almacenados en la base de datos.
        // Se realiza un casting a List<Product> porque findAll devuelve un Iterable.
        return (List<Product>) repository.findAll();
    }


    @Override
    @Transactional(readOnly = true)
    @SuppressWarnings("null")
    // Este método permite buscar un producto por su ID.
    // Al ser solo lectura, se marca como readOnly = true.
    public Product findById(@NonNull Long id) {

        // findById retorna un Optional; si el producto no existe, retorna null.
        return repository.findById(id).orElse(null);
    }


    @Override
    @Transactional
    @SuppressWarnings("null")
    @NonNull
    // @Transactional sin "readOnly" indica que este método modifica datos,
    // por lo que Spring maneja la transacción completa (commit/rollback).
    public Product save(@NonNull Product product) {

        // Guarda un nuevo producto o actualiza uno existente.
        // repository.save() es una operación de JPA proporcionada por CrudRepository.
        return repository.save(product);
    }


    @Override
    @Transactional
    @SuppressWarnings("null")
    // Este método elimina un producto por su ID.
    // Al modificar datos, requiere una transacción completa.
    public void deleteById(@NonNull Long id) {

        // deleteById elimina el registro directamente en la base de datos.
        repository.deleteById(id);
    }
}

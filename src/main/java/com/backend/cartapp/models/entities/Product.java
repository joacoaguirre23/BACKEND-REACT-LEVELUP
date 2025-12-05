package com.backend.cartapp.models.entities;

// Importaciones necesarias para trabajar con JPA (Java Persistence API)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "products") 
// @Entity indica que esta clase representa una tabla en la base de datos.
// @Table define el nombre exacto de la tabla (products).
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @Id → indica que el campo es la clave primaria del registro.
    // @GeneratedValue → define cómo se genera el ID automáticamente.
    // GenerationType.IDENTITY usa autoincremento en la base de datos.
    private Long id;

    // Código único del producto (ej: JM001, AC001, etc.)
    // Este código es funcional para mostrar productos y para búsquedas específicas.
    private String code;

    // Categoría del producto (ej: Juegos de Mesa, Accesorios, Consolas...)
    private String category;

    // Nombre del producto (ej: Catan, PC Gamer ROG, PlayStation 5)
    private String name;

    // Descripción extensa del producto
    // @Column(length = 2000) permite textos más largos sin errores de BD.
    @Column(length = 2000)
    private String description;

    // Empresa o tienda que distribuye el producto (Devir Chile, Logitech, etc.)
    private String distributor;

    // Fabricante real del producto (Sony, ASUS, Microsoft, etc.)
    private String manufacturer;

    // Nombre del archivo de imagen (ej: catan.png)
    // React construirá la ruta final usando esta cadena.
    private String img;

    // Precio del producto en pesos chilenos.
    private Long price;


    /* =======================
          Getters / Setters
       ======================= */

    // Devuelve el ID autogenerado
    public Long getId() {
        return id;
    }

    // Permite asignar el ID (generalmente manejado por JPA)
    public void setId(Long id) {
        this.id = id;
    }

    // Devuelve el código del producto
    public String getCode() {
        return code;
    }

    // Asigna el código del producto
    public void setCode(String code) {
        this.code = code;
    }

    // Obtiene la categoría
    public String getCategory() {
        return category;
    }

    // Asigna la categoría
    public void setCategory(String category) {
        this.category = category;
    }

    // Nombre del producto
    public String getName() {
        return name;
    }

    // Modifica el nombre del producto
    public void setName(String name) {
        this.name = name;
    }

    // Devuelve la descripción del producto
    public String getDescription() {
        return description;
    }

    // Modifica la descripción larga del producto
    public void setDescription(String description) {
        this.description = description;
    }

    // Devuelve el distribuidor
    public String getDistributor() {
        return distributor;
    }

    // Asigna el distribuidor
    public void setDistributor(String distributor) {
        this.distributor = distributor;
    }

    // Devuelve el fabricante del producto
    public String getManufacturer() {
        return manufacturer;
    }

    // Asigna el fabricante
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    // Devuelve la imagen (nombre del archivo)
    public String getImg() {
        return img;
    }

    // Asigna el nombre de la imagen
    public void setImg(String img) {
        this.img = img;
    }

    // Devuelve el precio del producto
    public Long getPrice() {
        return price;
    }

    // Asigna el precio
    public void setPrice(Long price) {
        this.price = price;
    }
}

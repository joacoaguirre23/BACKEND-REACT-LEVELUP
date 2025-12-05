package com.backend.cartapp.models.dto;

// Esta clase representa un DTO (Data Transfer Object).
// Su función es recibir los datos enviados desde el frontend
// en formato JSON cuando se crea un nuevo producto.
// De esta manera, NO exponemos directamente la entidad Product,
// lo cual es una buena práctica en aplicaciones backend.
public class ProductRequest {

    // Código identificador del producto (ej: JM001, AC001, etc.)
    private String code;

    // Categoría del producto (Juegos de Mesa, Consolas, Accesorios, etc.)
    private String category;

    // Nombre del producto (ej: Catan, PlayStation 5, etc.)
    private String name;

    // Descripción del producto — un texto más largo con detalles
    private String description;

    // Nombre del distribuidor (ej: Devir Chile, Sony Store)
    private String distributor;

    // Fabricante del producto (ej: Kosmos, Microsoft, ASUS)
    private String manufacturer;

    // Nombre del archivo de imagen (ej: "catan.png") que React buscará en /src/assets/
    private String img;

    // Precio del producto
    private Long price;


    // ================================
    // Getters y Setters
    // (Permiten acceder y modificar los atributos de forma controlada)
    // ================================

    public String getCode(){ return code; }
    public void setCode(String c){ this.code = c; }

    public String getCategory(){ return category; }
    public void setCategory(String c){ this.category = c; }

    public String getName(){ return name; }
    public void setName(String n){ this.name = n; }

    public String getDescription(){ return description; }
    public void setDescription(String d){ this.description = d; }

    public String getDistributor(){ return distributor; }
    public void setDistributor(String d){ this.distributor = d; }

    public String getManufacturer(){ return manufacturer; }
    public void setManufacturer(String m){ this.manufacturer = m; }

    public String getImg(){ return img; }
    public void setImg(String i){ this.img = i; }

    public Long getPrice(){ return price; }
    public void setPrice(Long p){ this.price = p; }
}

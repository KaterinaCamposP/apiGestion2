package cl.kibernumacademy.apiGestion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nombre is mandatory")
    @Size(max = 100)
    private String nombre;

    @NotBlank(message = "Descripcion is mandatory")
    @Size(max = 100)
    private String descripcion;

    @Min(value = 0, message = "Stock debe ser no negativo")
    private int stock;

    @DecimalMin(value = "0.0", inclusive = false, message = "Precio debe ser mayor que 0")
    private float precio;

    private boolean active;


    //Setters y getters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public boolean isActive(){ return active; }
    public void setActive(boolean active) {this.active = active; }
}

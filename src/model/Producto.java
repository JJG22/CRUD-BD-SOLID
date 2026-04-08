package model;

/**
 * Entidad Producto - Capa Model
 * 
 * Principio SOLID aplicado:
 * - S (Single Responsibility): Solo representa los datos de un producto.
 */
public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    private String categoria;

    // Constructor vacío
    public Producto() {}

    // Constructor sin ID (para crear nuevos)
    public Producto(String nombre, double precio, int cantidad, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    // Constructor completo (para leer de BD)
    public Producto(int id, String nombre, double precio, int cantidad, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    // ==================== Getters ====================

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getCategoria() {
        return categoria;
    }

    // ==================== Setters ====================

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // ==================== toString ====================

    @Override
    public String toString() {
        return String.format(
            "| %-4d | %-20s | $%-10.2f | %-8d | %-15s |",
            id, nombre, precio, cantidad, categoria
        );
    }
}

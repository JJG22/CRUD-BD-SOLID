package service;

import model.Producto;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz del Servicio de Productos
 * 
 * Principios SOLID aplicados:
 * - I (Interface Segregation): Operaciones de negocio enfocadas.
 * - D (Dependency Inversion): El Controller depende de esta abstracción.
 */
public interface IProductoService {

    /**
     * Crea un nuevo producto con validaciones de negocio.
     * @param producto Producto a crear
     * @return true si se creó exitosamente
     * @throws IllegalArgumentException si los datos son inválidos
     */
    boolean crear(Producto producto) throws IllegalArgumentException;

    /**
     * Busca un producto por su ID.
     * @param id ID del producto
     * @return Optional con el producto o vacío
     */
    Optional<Producto> buscarPorId(int id);

    /**
     * Lista todos los productos registrados.
     * @return Lista de productos
     */
    List<Producto> listarTodos();

    /**
     * Actualiza un producto existente con validaciones.
     * @param producto Producto con datos actualizados
     * @return true si se actualizó exitosamente
     * @throws IllegalArgumentException si los datos son inválidos
     */
    boolean actualizar(Producto producto) throws IllegalArgumentException;

    /**
     * Elimina un producto por su ID.
     * @param id ID del producto a eliminar
     * @return true si se eliminó exitosamente
     */
    boolean eliminar(int id);
}

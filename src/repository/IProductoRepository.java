package repository;

import model.Producto;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz del Repositorio de Productos
 * 
 * Principios SOLID aplicados:
 * - I (Interface Segregation): Interfaz pequeña y enfocada en operaciones CRUD.
 * - D (Dependency Inversion): Las capas superiores dependen de esta abstracción.
 * - O (Open/Closed): Se pueden crear nuevas implementaciones sin modificar el código existente.
 */
public interface IProductoRepository {

    /**
     * Crea un nuevo producto en la base de datos.
     * @param producto Producto a crear
     * @return true si se creó exitosamente
     */
    boolean crear(Producto producto);

    /**
     * Obtiene un producto por su ID.
     * @param id ID del producto
     * @return Optional con el producto encontrado o vacío
     */
    Optional<Producto> obtenerPorId(int id);

    /**
     * Obtiene todos los productos.
     * @return Lista de todos los productos
     */
    List<Producto> obtenerTodos();

    /**
     * Actualiza un producto existente.
     * @param producto Producto con los datos actualizados
     * @return true si se actualizó exitosamente
     */
    boolean actualizar(Producto producto);

    /**
     * Elimina un producto por su ID.
     * @param id ID del producto a eliminar
     * @return true si se eliminó exitosamente
     */
    boolean eliminar(int id);
}

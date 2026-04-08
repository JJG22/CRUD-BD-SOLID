package service;

import model.Producto;
import repository.IProductoRepository;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del Servicio de Productos
 * 
 * Principios SOLID aplicados:
 * - S (Single Responsibility): Solo contiene lógica de negocio y validaciones.
 * - D (Dependency Inversion): Depende de IProductoRepository (abstracción),
 *   NO de ProductoRepository (implementación concreta).
 * - O (Open/Closed): Se puede extender sin modificar el código existente.
 */
public class ProductoService implements IProductoService {

    // Dependencia inyectada por constructor (DIP)
    private final IProductoRepository repository;

    /**
     * Constructor con inyección de dependencias.
     * @param repository Implementación del repositorio
     */
    public ProductoService(IProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean crear(Producto producto) throws IllegalArgumentException {
        validarProducto(producto);
        return repository.crear(producto);
    }

    @Override
    public Optional<Producto> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a 0.");
        }
        return repository.obtenerPorId(id);
    }

    @Override
    public List<Producto> listarTodos() {
        return repository.obtenerTodos();
    }

    @Override
    public boolean actualizar(Producto producto) throws IllegalArgumentException {
        if (producto.getId() <= 0) {
            throw new IllegalArgumentException("El ID del producto es inválido.");
        }

        // Verificar que el producto existe
        Optional<Producto> existente = repository.obtenerPorId(producto.getId());
        if (existente.isEmpty()) {
            throw new IllegalArgumentException("No se encontró un producto con ID: " + producto.getId());
        }

        validarProducto(producto);
        return repository.actualizar(producto);
    }

    @Override
    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a 0.");
        }

        Optional<Producto> existente = repository.obtenerPorId(id);
        if (existente.isEmpty()) {
            throw new IllegalArgumentException("No se encontró un producto con ID: " + id);
        }

        return repository.eliminar(id);
    }

    // ==================== Validaciones ====================

    /**
     * Valida los datos del producto antes de crear o actualizar.
     * @param producto Producto a validar
     * @throws IllegalArgumentException si algún dato es inválido
     */
    private void validarProducto(Producto producto) throws IllegalArgumentException {
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (producto.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (producto.getCantidad() < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (producto.getCategoria() == null || producto.getCategoria().trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía.");
        }
    }
}

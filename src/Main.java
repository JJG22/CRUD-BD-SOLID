import controller.ProductoController;
import repository.IProductoRepository;
import repository.ProductoRepository;
import service.IProductoService;
import service.ProductoService;
import util.DatabaseConnection;

/**
 * Punto de entrada de la aplicación CRUD de Productos.
 * 
 * Aquí se realiza la INYECCIÓN DE DEPENDENCIAS manual,
 * conectando todas las capas de la arquitectura.
 * 
 * Flujo de dependencias (Dependency Inversion Principle):
 * 
 *   Main → Controller → IProductoService ← ProductoService
 *                                              ↓
 *                                    IProductoRepository ← ProductoRepository
 *                                                              ↓
 *                                                      DatabaseConnection (SQLite)
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║          🚀 CRUD JAVA + SQLITE          ║");
        System.out.println("║     Principios SOLID + Capas (MVC)       ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // ========================================
        // INYECCIÓN DE DEPENDENCIAS (DIP - SOLID)
        // ========================================

        // 1. Capa Repository (acceso a datos)
        IProductoRepository repository = new ProductoRepository();

        // 2. Capa Service (lógica de negocio) — depende de la INTERFAZ del repository
        IProductoService service = new ProductoService(repository);

        // 3. Capa Controller (interacción usuario) — depende de la INTERFAZ del service
        ProductoController controller = new ProductoController(service);

        // 4. Iniciar la aplicación
        controller.iniciar();

        // 5. Cerrar conexión al salir
        DatabaseConnection.closeConnection();
    }
}

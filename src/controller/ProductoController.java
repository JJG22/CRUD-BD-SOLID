package controller;

import model.Producto;
import service.IProductoService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Controlador de Productos - Capa Controller
 * 
 * Principios SOLID aplicados:
 * - S (Single Responsibility): Solo gestiona el flujo del menú y la interacción con el usuario.
 * - D (Dependency Inversion): Depende de IProductoService (abstracción).
 */
public class ProductoController {

    private final IProductoService service;
    private final Scanner scanner;

    /**
     * Constructor con inyección de dependencias.
     * @param service Implementación del servicio
     */
    public ProductoController(IProductoService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal y gestiona las opciones.
     */
    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("👉 Seleccione una opción: ");

            switch (opcion) {
                case 1 -> crearProducto();
                case 2 -> listarProductos();
                case 3 -> buscarProducto();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 6 -> System.out.println("\n👋 ¡Hasta luego!");
                default -> System.out.println("\n⚠️  Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 6);
    }

    // ==================== Menú ====================

    private void mostrarMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║     📦 SISTEMA DE GESTIÓN DE PRODUCTOS   ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. ➕ Crear producto                    ║");
        System.out.println("║  2. 📋 Listar todos los productos        ║");
        System.out.println("║  3. 🔍 Buscar producto por ID            ║");
        System.out.println("║  4. ✏️  Actualizar producto               ║");
        System.out.println("║  5. 🗑️  Eliminar producto                ║");
        System.out.println("║  6. 🚪 Salir                             ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ==================== Operaciones CRUD ====================

    private void crearProducto() {
        System.out.println("\n--- ➕ CREAR PRODUCTO ---");

        String nombre = leerTexto("Nombre: ");
        double precio = leerDecimal("Precio: $");
        int cantidad = leerEntero("Cantidad: ");
        String categoria = leerTexto("Categoría: ");

        Producto producto = new Producto(nombre, precio, cantidad, categoria);

        try {
            if (service.crear(producto)) {
                System.out.println("✅ Producto creado exitosamente.");
            } else {
                System.out.println("❌ No se pudo crear el producto.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️  Error: " + e.getMessage());
        }
    }

    private void listarProductos() {
        System.out.println("\n--- 📋 LISTA DE PRODUCTOS ---");

        List<Producto> productos = service.listarTodos();

        if (productos.isEmpty()) {
            System.out.println("📭 No hay productos registrados.");
            return;
        }

        imprimirEncabezado();
        for (Producto p : productos) {
            System.out.println(p);
        }
        imprimirLinea();
        System.out.println("Total: " + productos.size() + " producto(s)");
    }

    private void buscarProducto() {
        System.out.println("\n--- 🔍 BUSCAR PRODUCTO ---");

        int id = leerEntero("Ingrese el ID: ");

        try {
            Optional<Producto> resultado = service.buscarPorId(id);

            if (resultado.isPresent()) {
                imprimirEncabezado();
                System.out.println(resultado.get());
                imprimirLinea();
            } else {
                System.out.println("📭 No se encontró un producto con ID: " + id);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️  Error: " + e.getMessage());
        }
    }

    private void actualizarProducto() {
        System.out.println("\n--- ✏️  ACTUALIZAR PRODUCTO ---");

        int id = leerEntero("Ingrese el ID del producto a actualizar: ");

        try {
            Optional<Producto> existente = service.buscarPorId(id);

            if (existente.isEmpty()) {
                System.out.println("📭 No se encontró un producto con ID: " + id);
                return;
            }

            Producto actual = existente.get();
            System.out.println("Producto actual:");
            imprimirEncabezado();
            System.out.println(actual);
            imprimirLinea();

            System.out.println("\n(Deje vacío para mantener el valor actual)");

            String nombre = leerTextoOpcional("Nuevo nombre [" + actual.getNombre() + "]: ");
            String precioStr = leerTextoOpcional("Nuevo precio [$" + actual.getPrecio() + "]: ");
            String cantidadStr = leerTextoOpcional("Nueva cantidad [" + actual.getCantidad() + "]: ");
            String categoria = leerTextoOpcional("Nueva categoría [" + actual.getCategoria() + "]: ");

            Producto actualizado = new Producto(
                id,
                nombre.isEmpty() ? actual.getNombre() : nombre,
                precioStr.isEmpty() ? actual.getPrecio() : Double.parseDouble(precioStr),
                cantidadStr.isEmpty() ? actual.getCantidad() : Integer.parseInt(cantidadStr),
                categoria.isEmpty() ? actual.getCategoria() : categoria
            );

            if (service.actualizar(actualizado)) {
                System.out.println("✅ Producto actualizado exitosamente.");
            } else {
                System.out.println("❌ No se pudo actualizar el producto.");
            }
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Error: Ingrese un valor numérico válido.");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️  Error: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        System.out.println("\n--- 🗑️  ELIMINAR PRODUCTO ---");

        int id = leerEntero("Ingrese el ID del producto a eliminar: ");

        try {
            Optional<Producto> existente = service.buscarPorId(id);

            if (existente.isEmpty()) {
                System.out.println("📭 No se encontró un producto con ID: " + id);
                return;
            }

            System.out.println("Producto a eliminar:");
            imprimirEncabezado();
            System.out.println(existente.get());
            imprimirLinea();

            String confirmacion = leerTexto("¿Está seguro? (s/n): ");
            if (confirmacion.equalsIgnoreCase("s")) {
                if (service.eliminar(id)) {
                    System.out.println("✅ Producto eliminado exitosamente.");
                } else {
                    System.out.println("❌ No se pudo eliminar el producto.");
                }
            } else {
                System.out.println("↩️  Operación cancelada.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️  Error: " + e.getMessage());
        }
    }

    // ==================== Utilidades de Entrada ====================

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Ingrese un número entero válido.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Ingrese un número decimal válido.");
            }
        }
    }

    // ==================== Formato de Tabla ====================

    private void imprimirEncabezado() {
        imprimirLinea();
        System.out.printf("| %-4s | %-20s | %-11s | %-8s | %-15s |%n",
            "ID", "NOMBRE", "PRECIO", "CANT.", "CATEGORÍA");
        imprimirLinea();
    }

    private void imprimirLinea() {
        System.out.println("+------+----------------------+-------------+----------+-----------------+");
    }
}

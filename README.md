# 📦 CRUD Java — Gestión de Productos

Aplicación de consola en **Java** que implementa un CRUD completo de **Productos** utilizando **SQLite** como base de datos, con **principios SOLID** y **arquitectura por capas**.

## 📋 Requisitos

- [Java JDK 17+](https://adoptium.net/)
- SQLite JDBC (incluido en `lib/`)

## 🏗️ Arquitectura por Capas

```
┌─────────────────────────────────────────────────┐
│                    Main.java                     │
│            (Inyección de Dependencias)           │
├─────────────────────────────────────────────────┤
│              Controller Layer                    │
│         ProductoController.java                  │
│     (Menú interactivo + flujo de usuario)        │
├──────────────────┬──────────────────────────────┤
│   Service Layer  │      IProductoService         │
│  ProductoService │   (Lógica de negocio +        │
│                  │    validaciones)               │
├──────────────────┼──────────────────────────────┤
│ Repository Layer │   IProductoRepository          │
│ProductoRepository│   (Acceso a datos - JDBC)     │
├──────────────────┴──────────────────────────────┤
│                  Util Layer                      │
│            DatabaseConnection.java               │
│          (Singleton - Conexión SQLite)            │
└─────────────────────────────────────────────────┘
```

## 📂 Estructura del Proyecto

```
CrudJava/
├── src/
│   ├── model/
│   │   └── Producto.java              ← Entidad
│   ├── repository/
│   │   ├── IProductoRepository.java   ← Interfaz (DIP)
│   │   └── ProductoRepository.java    ← Implementación JDBC
│   ├── service/
│   │   ├── IProductoService.java      ← Interfaz (DIP)
│   │   └── ProductoService.java       ← Lógica de negocio
│   ├── controller/
│   │   └── ProductoController.java    ← Menú interactivo
│   ├── util/
│   │   └── DatabaseConnection.java    ← Singleton BD
│   └── Main.java                      ← Punto de entrada
├── lib/
│   └── sqlite-jdbc-3.42.0.0.jar
├── compile.bat
├── run.bat
├── .gitignore
└── README.md
```

## 🚀 Cómo Ejecutar

### Compilar
```bash
compile.bat
```

### Ejecutar
```bash
run.bat
```

### O manualmente
```bash
javac -cp "lib\sqlite-jdbc-3.42.0.0.jar" -d out src\Main.java src\model\*.java src\util\*.java src\repository\*.java src\service\*.java src\controller\*.java
java -cp "out;lib\sqlite-jdbc-3.42.0.0.jar" Main
```

## ✅ Principios SOLID Aplicados

| Principio | Aplicación |
|-----------|-----------|
| **S** — Single Responsibility | Cada clase tiene una sola responsabilidad |
| **O** — Open/Closed | Interfaces permiten extensión sin modificación |
| **L** — Liskov Substitution | Las implementaciones son intercambiables |
| **I** — Interface Segregation | Interfaces pequeñas y enfocadas |
| **D** — Dependency Inversion | Clases dependen de abstracciones (interfaces) |

## 🔧 Funcionalidades

| # | Función | Descripción |
|---|---------|-------------|
| 1 | ➕ Crear | Registrar un nuevo producto |
| 2 | 📋 Listar | Ver todos los productos en tabla |
| 3 | 🔍 Buscar | Buscar producto por ID |
| 4 | ✏️ Actualizar | Modificar datos de un producto |
| 5 | 🗑️ Eliminar | Eliminar producto con confirmación |
| 6 | 🚪 Salir | Cerrar la aplicación |

## 👤 Autor

JJG22

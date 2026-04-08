@echo off
echo ========================================
echo   Compilando CRUD Java + SQLite...
echo ========================================

if not exist "out" mkdir out

javac -cp "lib\sqlite-jdbc-3.42.0.0.jar" -d out src\Main.java src\model\Producto.java src\util\DatabaseConnection.java src\repository\IProductoRepository.java src\repository\ProductoRepository.java src\service\IProductoService.java src\service\ProductoService.java src\controller\ProductoController.java

if %ERRORLEVEL% == 0 (
    echo ✅ Compilación exitosa!
    echo Ejecute: run.bat
) else (
    echo ❌ Error en la compilación.
)

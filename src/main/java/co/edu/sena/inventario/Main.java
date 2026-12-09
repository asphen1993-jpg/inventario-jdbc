package co.edu.sena.inventario;

import co.edu.sena.inventario.dao.ProductoDAO;
import co.edu.sena.inventario.dao.ProductoDAOImpl;
import co.edu.sena.inventario.modelo.Producto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Punto de entrada del módulo de inventario. Presenta un menú en consola
 * que ejecuta las operaciones CRUD sobre la tabla producto.
 */
public class Main {

    private static final Scanner TECLADO = new Scanner(System.in);
    private static final ProductoDAO PRODUCTO_DAO = new ProductoDAOImpl();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            ejecutarOpcion(opcion);
        } while (opcion != 0);
        TECLADO.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== INVENTARIO - MENÚ PRINCIPAL =====");
        System.out.println("1. Registrar producto   (INSERT)");
        System.out.println("2. Listar productos     (SELECT)");
        System.out.println("3. Buscar por ID        (SELECT)");
        System.out.println("4. Actualizar producto  (UPDATE)");
        System.out.println("5. Eliminar producto    (DELETE)");
        System.out.println("0. Salir");
    }

    private static void ejecutarOpcion(int opcion) {
        try {
            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> listarProductos();
                case 3 -> buscarProducto();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opción no válida.");
            }
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }

    private static void registrarProducto() throws SQLException {
        Producto producto = leerDatosProducto(0);
        int idGenerado = PRODUCTO_DAO.insertar(producto);
        System.out.println("Producto registrado con ID " + idGenerado + ".");
    }

    private static void listarProductos() throws SQLException {
        List<Producto> productos = PRODUCTO_DAO.listarTodos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        }
        productos.forEach(System.out::println);
    }

    private static void buscarProducto() throws SQLException {
        int id = leerEntero("ID del producto: ");
        Optional<Producto> encontrado = PRODUCTO_DAO.buscarPorId(id);
        System.out.println(encontrado.map(Producto::toString)
                .orElse("No existe un producto con ID " + id + "."));
    }

    private static void actualizarProducto() throws SQLException {
        int id = leerEntero("ID del producto a actualizar: ");
        if (PRODUCTO_DAO.buscarPorId(id).isEmpty()) {
            System.out.println("No existe un producto con ID " + id + ".");
            return;
        }
        Producto producto = leerDatosProducto(id);
        boolean actualizado = PRODUCTO_DAO.actualizar(producto);
        System.out.println(actualizado ? "Producto actualizado." : "No se pudo actualizar el producto.");
    }

    private static void eliminarProducto() throws SQLException {
        int id = leerEntero("ID del producto a eliminar: ");
        String confirmacion = leerTexto("¿Confirma la eliminación? (S/N): ");
        if (!confirmacion.equalsIgnoreCase("S")) {
            System.out.println("Operación cancelada.");
            return;
        }
        boolean eliminado = PRODUCTO_DAO.eliminar(id);
        System.out.println(eliminado ? "Producto eliminado." : "No existe un producto con ID " + id + ".");
    }

    private static Producto leerDatosProducto(int id) {
        String nombre = leerTexto("Nombre: ");
        String descripcion = leerTexto("Descripción: ");
        BigDecimal precio = leerPrecio("Precio: ");
        int cantidad = leerEntero("Cantidad: ");
        return new Producto(id, nombre, descripcion, precio, cantidad);
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return TECLADO.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static BigDecimal leerPrecio(String mensaje) {
        while (true) {
            try {
                return new BigDecimal(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un precio válido (ejemplo: 2500.50).");
            }
        }
    }
}

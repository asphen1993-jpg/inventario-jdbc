package co.edu.sena.inventario.dao;

import co.edu.sena.inventario.modelo.Producto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de acceso a datos para la entidad Producto (operaciones CRUD).
 */
public interface ProductoDAO {

    /** Inserta un producto y retorna el ID generado por la base de datos. */
    int insertar(Producto producto) throws SQLException;

    /** Busca un producto por su identificador. */
    Optional<Producto> buscarPorId(int idProducto) throws SQLException;

    /** Retorna todos los productos ordenados por ID. */
    List<Producto> listarTodos() throws SQLException;

    /** Actualiza los datos de un producto. Retorna true si se modificó algún registro. */
    boolean actualizar(Producto producto) throws SQLException;

    /** Elimina un producto por su identificador. Retorna true si se eliminó. */
    boolean eliminar(int idProducto) throws SQLException;
}

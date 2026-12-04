package cl.novaplay.novaplay.dao;

import cl.novaplay.novaplay.model.Producto;

import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {
    void agregar(Producto p) throws SQLException;
    List<Producto> listar() throws SQLException;
    Producto buscarPorCodigo(String codigo) throws SQLException;
    void actualizarEstado(String codigo, String estado) throws SQLException;
    void eliminar(String codigo) throws SQLException;
}

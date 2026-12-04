package cl.novaplay.novaplay.dao;

import cl.novaplay.novaplay.model.Producto;
import java.util.List;

public interface ProductoDAO {
    void agregar(Producto p) throws PersistenciaException;
    List<Producto> listar() throws PersistenciaException;
    Producto buscarPorCodigo(String codigo) throws PersistenciaException;
    void actualizarEstado(String codigo, String estado) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
}

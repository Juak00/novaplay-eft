package cl.novaplay.novaplay.repository;

import cl.novaplay.novaplay.dao.PersistenciaException;
import cl.novaplay.novaplay.dao.ProductoDAO;
import cl.novaplay.novaplay.dao.ProductoDAOImpl;
import cl.novaplay.novaplay.model.Producto;

import java.util.List;

public class ProductoRepository {
    private ProductoDAO dao = new ProductoDAOImpl();

    public void registrar(Producto p) throws PersistenciaException {
        dao.agregar(p);
    }
    public List<Producto> listar() throws PersistenciaException {
        return dao.listar();
    }
    public Producto buscar(String codigo) throws PersistenciaException {
        return dao.buscarPorCodigo(codigo);
    }
    public void cambiarEstado(String codigo, String estado) throws PersistenciaException {
        dao.actualizarEstado(codigo, estado);
    }
    public void eliminar(String codigo) throws PersistenciaException {
        dao.eliminar(codigo);
    }
}

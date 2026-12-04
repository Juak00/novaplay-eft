package cl.novaplay.novaplay.repository;

import cl.novaplay.novaplay.dao.PersistenciaException;
import cl.novaplay.novaplay.dao.ProductoDAO;
import cl.novaplay.novaplay.dao.ProductoDAOImpl;
import cl.novaplay.novaplay.model.Producto;

import java.util.List;

public class ProductoRepository {
    private ProductoDAO dao = new ProductoDAOImpl();

    public void registrar(Producto p) throws PersistenciaException {
       if (p.getNombre() == null || p.getNombre().length() < 3 || p.getNombre().length() > 60){
           throw new IllegalArgumentException("el nombre debe tener entre 3 y 60 caracteres.");
       }
        if (p.getMarca() == null || p.getMarca().length() < 2 || p.getMarca().length() > 40) {
            throw new IllegalArgumentException("La marca debe tener entre 2 y 40 caracteres.");
        }
        if(p.getPrecioBase() == null || p.getPrecioBase() < 1000 || p.getPrecioBase() > 1500000){
            throw new IllegalArgumentException("El precio base debe estar entre 1.000 y 1.500.000.");
        }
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

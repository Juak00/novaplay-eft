package cl.novaplay.novaplay.repository;

import cl.novaplay.novaplay.dao.*;
import cl.novaplay.novaplay.model.Accesorio;
import cl.novaplay.novaplay.model.Consola;
import cl.novaplay.novaplay.model.Producto;
import cl.novaplay.novaplay.model.Videojuego;

import java.util.List;

public class ProductoRepository {
    private ProductoDAO dao = new ProductoDAOImpl();

    private ClienteDAO clienteDAO = new ClienteDAOImpl();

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
        if (p.getCodigo() == null || p.getCodigo().isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        if (p instanceof Videojuego && !p.getCodigo().matches("VJ-\\d{4}")) {
            throw new IllegalArgumentException("El código del videojuego debe ser VJ- y 4 dígitos (ej: VJ-0101).");
        }
        if (p instanceof Consola && !p.getCodigo().matches("CS-\\d{3}[A-Z]")) {
            throw new IllegalArgumentException("El código de la consola debe ser CS-, 3 dígitos y una letra mayúscula (ej: CS-102A).");
        }
        if (p instanceof Accesorio && !p.getCodigo().matches("AC-[A-Z]{2}\\d{3}")) {
            throw new IllegalArgumentException("El código del accesorio debe ser AC-, 2 letras mayúsculas y 3 dígitos (ej: AC-MK201).");
        }
        if (p instanceof Consola c && (c.getAlmacenamientoGB() < 128 || c.getAlmacenamientoGB() > 2000)) {
            throw new IllegalArgumentException("El almacenamiento debe estar entre 128 y 2000 GB.");
        }
        if (p instanceof Consola c && (c.getMesesGarantia() < 6 || c.getMesesGarantia() > 36)) {
            throw new IllegalArgumentException("La garantía de la consola debe estar entre 6 y 36 meses.");
        }
        if (p instanceof Accesorio a && (a.getMesesGarantia() < 3 || a.getMesesGarantia() > 24)) {
            throw new IllegalArgumentException("La garantía del accesorio debe estar entre 3 y 24 meses.");
        }
        if (p instanceof Accesorio a && !"Inalámbrico".equals(a.getConexion()) && !"Con cable".equals(a.getConexion())) {
            throw new IllegalArgumentException("La conexión debe ser Inalámbrico o Con cable.");
        }
        if (p instanceof Videojuego v && !"PlayStation".equals(v.getPlataforma()) && !"PC".equals(v.getPlataforma()) && !"Xbox".equals(v.getPlataforma()) &&  !"Switch".equals(v.getPlataforma())) {
            throw new IllegalArgumentException("La plataforma debe ser PC, PlayStation, Xbox o Switch.");
        }
        if (p instanceof Videojuego v && !"Estándar".equals(v.getEdicion()) && !"Deluxe".equals(v.getEdicion()) && !"Coleccionista".equals(v.getEdicion())) {
            throw new IllegalArgumentException("La edición debe ser Estándar, Deluxe o Coleccionista.");
        }
        if (buscar(p.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con ese código.");
        }
        if (p.getRutCliente() == null || p.getRutCliente().isBlank()){
             throw new IllegalArgumentException("Ingrese el RUT del cliente");
        } else {
            if (clienteDAO.buscarPorRut(p.getRutCliente()) == null){
                throw new IllegalArgumentException("El cliente no existe");
            }
        }
        List<Producto> todos = dao.listar();
        int contador = 0;
        for (Producto x: todos) {
            if(p.getRutCliente().equals(x.getRutCliente()) && !"Retirado".equals(x.getEstado())){
            contador = contador + 1;}
        }
        if(contador >= 4){
            throw new IllegalArgumentException("El cliente ya tiene 4 productos reservados");
        }
        int mismoTipo = 0;
        for (Producto x: todos) {
            if(x.getClass() == p.getClass() && !"Retirado".equals(x.getEstado())) {
                mismoTipo = mismoTipo + 1; }
            }
            if(p instanceof Consola && mismoTipo >= 3){
                throw new IllegalArgumentException("No se pueden reservar más de 3 consolas");
            }
            if (p instanceof Accesorio && mismoTipo >= 8){
                throw new IllegalArgumentException("No se pueden reservar más de 8 accesorios");
            }
            if (p instanceof Videojuego && mismoTipo >= 12){
                throw new IllegalArgumentException("No se pueden reservar más de 12 videojuegos");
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

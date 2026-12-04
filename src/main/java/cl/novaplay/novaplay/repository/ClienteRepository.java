package cl.novaplay.novaplay.repository;

import cl.novaplay.novaplay.dao.ClienteDAO;
import cl.novaplay.novaplay.dao.ClienteDAOImpl;
import cl.novaplay.novaplay.dao.PersistenciaException;
import cl.novaplay.novaplay.model.Cliente;

import java.util.List;

public class ClienteRepository {
    private ClienteDAO dao = new ClienteDAOImpl();

    public void registrar(Cliente c) throws PersistenciaException {
        if (c.getRut() == null || c.getRut().isBlank()) {
            throw new IllegalArgumentException("El RUT es obligatorio.");
        }
        if (c.getNombreCompleto() == null || c.getNombreCompleto().isBlank()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio.");
        }
        if (c.getTelefono() == null || c.getTelefono().length() != 9 || !c.getTelefono().startsWith("9")) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos y empezar con 9.");
        }
        if (dao.buscarPorRut(c.getRut()) != null)  throw new IllegalArgumentException("Ya existe un cliente con ese RUT.");
        dao.agregar(c);
    }

    public List<Cliente> listar() throws PersistenciaException {
        return dao.listar();
    }

    public Cliente buscar(String rut) throws PersistenciaException {
        return dao.buscarPorRut(rut);
    }
}
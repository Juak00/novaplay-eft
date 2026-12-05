package cl.novaplay.novaplay.dao;

import cl.novaplay.novaplay.model.Cliente;

import java.util.List;

public interface ClienteDAO {
    void agregar(Cliente c) throws PersistenciaException;
    List<Cliente> listar() throws PersistenciaException;
    Cliente buscarPorRut(String rut) throws PersistenciaException;
}

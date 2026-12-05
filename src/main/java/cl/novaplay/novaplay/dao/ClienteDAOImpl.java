package cl.novaplay.novaplay.dao;

import cl.novaplay.novaplay.model.Cliente;
import cl.novaplay.novaplay.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {
    @Override
    public void agregar(Cliente c) throws PersistenciaException {
        String sql = "INSERT INTO cliente(rut, nombre_completo, telefono) VALUES (?,?,?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, c.getTelefono());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el cliente: " + c.getRut() + ".", e);
        }
    }

    @Override
    public List<Cliente> listar() throws PersistenciaException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT rut, nombre_completo, telefono FROM cliente ";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(crearCliente(rs));

            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible leer los clientes.", e);
        }
        return clientes;
    }

    private Cliente crearCliente(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getString("rut"),
                rs.getString("nombre_completo"),
                rs.getString("telefono"));
    }

    @Override
    public Cliente buscarPorRut(String rut) throws PersistenciaException {
        String sql = "SELECT rut, nombre_completo, telefono FROM cliente WHERE rut = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return crearCliente(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible buscar el cliente: " + rut, e);
        }
        return null;
    }
}

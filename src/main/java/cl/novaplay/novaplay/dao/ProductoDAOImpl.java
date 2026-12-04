package cl.novaplay.novaplay.dao;

import cl.novaplay.novaplay.model.*;
import cl.novaplay.novaplay.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements ProductoDAO{
    @Override
    public void agregar(Producto p) throws PersistenciaException {
        String sql = "INSERT INTO producto(codigo, tipo, nombre, marca, precio_base, estado, plataforma, edicion, almacenamiento_gb, conexion, meses_garantia, rut_cliente) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try(Connection con = ConexionBD.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            agregarParametro(ps, p);
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("No fue posible registrar el producto: " + p.getCodigo() + ".",e);
        }
    }


    @Override
    public List<Producto> listar() throws PersistenciaException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT codigo, tipo, nombre, marca, precio_base, estado, plataforma, edicion, almacenamiento_gb, conexion, meses_garantia, rut_cliente FROM producto ";
        try(Connection con = ConexionBD.getConexion();
        PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs  = ps.executeQuery()) {

            while (rs.next()) {
                productos.add(crearProducto(rs));
            }
        }catch (SQLException e){
            throw new PersistenciaException("No fue posible leer los productos.",e);
        }
        return productos;
    }

    private Producto crearProducto(ResultSet rs) throws SQLException {
        Producto producto;
        String tipo = rs.getString("tipo");
        if("Videojuego".equals(tipo)) {
            producto = new Videojuego(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("marca"),
                    rs.getInt("precio_base"),
                    rs.getString("plataforma"),
                    rs.getString("edicion"));
        } else if ("Consola".equals(tipo)) {
            producto = new Consola(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("marca"),
                    rs.getInt("precio_base"),
                    rs.getInt("almacenamiento_gb"),
                    rs.getInt("meses_garantia"));
        } else {
            producto = new Accesorio(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("marca"),
                    rs.getInt("precio_base"),
                    rs.getString("conexion"),
                    rs.getInt("meses_garantia"));
        }
        producto.setEstado(rs.getString("estado"));
        producto.setRutCliente(rs.getString("rut_cliente"));
        return producto;
    }


    @Override
    public Producto buscarPorCodigo(String codigo) throws PersistenciaException {
            String sql = "SELECT codigo, tipo, nombre, marca, precio_base, estado, plataforma, edicion, almacenamiento_gb, conexion, meses_garantia, rut_cliente FROM producto WHERE codigo = ?";
            try (Connection con = ConexionBD.getConexion();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return crearProducto(rs);
                    }
                }
            } catch (SQLException e) {
                throw new PersistenciaException("No fue posible buscar el producto: " + codigo, e);
            }
            return null;
        }

    @Override
    public void actualizarEstado(String codigo, String estado) throws PersistenciaException {
        String sql = "UPDATE producto SET estado = ? WHERE codigo = ?";
        try(Connection con = ConexionBD.getConexion();
        PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setString(2, codigo);
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("No fue posible actualizar el estado del producto: " + codigo,e);
        }

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM producto WHERE codigo = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el producto: " + codigo, e);
        }
    }

    private void agregarParametro(PreparedStatement ps, Producto p) throws SQLException {
        ps.setString(1, p.getCodigo());
        String tipo = "";
        if (p instanceof Videojuego) {
            tipo = "Videojuego";
        } else if (p instanceof Consola) {
            tipo = "Consola";
        } else if (p instanceof Accesorio) {
            tipo = "Accesorio";
        }
        ps.setString(2, tipo);
        ps.setString(3, p.getNombre());
        ps.setString(4, p.getMarca());
        ps.setInt(5, p.getPrecioBase());
        ps.setString(6, p.getEstado());
        if(p instanceof Videojuego v) {
            ps.setString(7, v.getPlataforma());
            ps.setString(8, v.getEdicion());
        } else {
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.VARCHAR);
        }
        if (p instanceof Consola c ) {
            ps.setInt(9, c.getAlmacenamientoGB());
        } else {
            ps.setNull(9, Types.INTEGER);
        }
        if (p instanceof Accesorio a) {
            ps.setString(10, a.getConexion());
        } else {
            ps.setNull(10, Types.VARCHAR);
        }
        if(p instanceof Garantizable g){
            ps.setInt(11, g.getMesesGarantia());
        } else {
            ps.setNull(11, Types.INTEGER);
        }
        ps.setString(12, p.getRutCliente());
    }

}

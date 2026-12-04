package cl.novaplay.novaplay.model;

public class Accesorio extends Producto  implements Garantizable{
    private String conexion;
    private Integer mesesGarantia;

    public Accesorio(String codigo, String nombre, String marca, Integer precioBase, String conexion, Integer mesesGarantia) {
        super(codigo, nombre, marca, precioBase);
        this.conexion = conexion;
        this.mesesGarantia = mesesGarantia;
    }

    public String getConexion() {
        return conexion;
    }

    public void setConexion(String conexion) {
        this.conexion = conexion;
    }

    public void setMesesGarantia(Integer mesesGarantia) {
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public int getMesesGarantia() {
        return mesesGarantia;
    }

    @Override
    public Integer calcularPrecioFinal() {
        int recargo = 0;
        if ("Inalámbrico".equals(conexion)) {
            recargo += 5000;
        }
        if (mesesGarantia > 12) {
            recargo += 4000;
        }
        return getPrecioBase() + recargo;
    }
}



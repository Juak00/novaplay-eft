package cl.novaplay.novaplay.model;

public class Consola  extends Producto implements Garantizable{
    private Integer almacenamientoGB;
    private Integer mesesGarantia;

    public Consola(String codigo, String nombre, String marca, Integer precioBase, Integer almacenamientoGB, Integer mesesGarantia) {
        super(codigo, nombre, marca, precioBase);
        this.almacenamientoGB = almacenamientoGB;
        this.mesesGarantia = mesesGarantia;
    }

    public Integer getAlmacenamientoGB() {
        return almacenamientoGB;
    }

    public void setAlmacenamientoGB(Integer almacenamientoGB) {
        this.almacenamientoGB = almacenamientoGB;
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
        if(almacenamientoGB > 1000){
            recargo += 15000;
        }
        if(mesesGarantia > 12){
            recargo += 8000;
        }
        return getPrecioBase() + recargo;
    }
}

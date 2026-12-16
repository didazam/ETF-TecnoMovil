package model;

public class Tablet extends Dispositivo implements Garantizable {
    private boolean incluyeLapiz;
    private String tipoPantalla;

    public Tablet(String codigo, String marca, String modelo, double pulgadaPantalla, int almacenamiento, int capacidadBateria, int memoriaRam, String estadoDispositivo,Sucursal sucursal, boolean incluyeLapiz, String tipoPantalla) {
        super(codigo, marca, modelo, pulgadaPantalla, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,sucursal);
        this.setIncluyeLapiz(incluyeLapiz);
        this.setTipoPantalla(tipoPantalla);
    }

    public boolean getIncluyeLapiz() {
        return incluyeLapiz;
    }

    public void setIncluyeLapiz(boolean incluyeLapiz) {
        this.incluyeLapiz = incluyeLapiz;
    }

    public String getTipoPantalla() {
        return tipoPantalla;
    }

    public void setTipoPantalla(String tipoPantalla) {
        if(tipoPantalla==null){
            throw new IllegalArgumentException("seleccione tipo de pantalla");
        }
        this.tipoPantalla = tipoPantalla;
    }

    @Override
    public double calcularPrecioEstimado() {
        return 200000 + this.getMemoriaRam() * 5000 + (this.getIncluyeLapiz() ? 30000 : 0) + (this.getTipoPantalla().equalsIgnoreCase("oled") ? 50000 : 0 );
    }

    @Override
    public String getTipo() {
        return "Tablet";
    }

    @Override
    public double calcularCostoGarantia() {
        return calcularPrecioEstimado()*0.08;
    }
}
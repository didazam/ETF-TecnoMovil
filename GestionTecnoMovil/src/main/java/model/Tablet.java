package model;

import java.io.Serializable;

public class Tablet extends Dispositivo implements Garantizable {
    private Boolean incluyeLapiz;
    private String tipoPantalla;

    public Tablet(String marca, String modelo, double pulgadaPantalla, int almacenamiento, int capacidadBateria, int memoriaRam, Boolean incluyeLapiz, String tipoPantalla) {
        super(marca, modelo, pulgadaPantalla, almacenamiento, capacidadBateria, memoriaRam);
        this.incluyeLapiz = incluyeLapiz;
        this.tipoPantalla = tipoPantalla;
    }

    public Boolean getIncluyeLapiz() {
        return incluyeLapiz;
    }

    public void setIncluyeLapiz(Boolean incluyeLapiz) {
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
    public double calcularCostoGarantia() {
        return calcularPrecioEstimado()*0.08;
    }
}

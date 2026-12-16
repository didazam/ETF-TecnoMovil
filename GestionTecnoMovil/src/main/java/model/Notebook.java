package model;

public class Notebook extends Dispositivo implements Garantizable{
    private String TipoUso;
    private boolean TecladoIlum;

    public Notebook(String codigo, String marca, String modelo, double pulgadaPantalla, int almacenamiento, int capacidadBateria, int memoriaRam, String estadoDispositivo,Sucursal sucursal, String tipoUso, boolean tecladoIlum) {
        super(codigo, marca, modelo, pulgadaPantalla, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,sucursal);
        this.setTecladoIlum(tecladoIlum);
        this.setTipoUso(tipoUso);
    }

    public String getTipoUso() {
        return TipoUso;
    }

    public void setTipoUso(String tipoUso) {
        if(tipoUso == null){
            throw new IllegalArgumentException("Seleccione el tipo de uso");
        }
        this.TipoUso = tipoUso;
    }

    public boolean isTecladoIlum() {
        return TecladoIlum;
    }

    public void setTecladoIlum(boolean tecladoIlum) {
        this.TecladoIlum = tecladoIlum;
    }

    @Override
    public double calcularPrecioEstimado() {
        return 420000 + 8000*this.getMemoriaRam()+(this.getTipoUso().equalsIgnoreCase("gamer") ? 150000:0) + (this.isTecladoIlum() ? 25000 : 0);
    }

    @Override
    public String getTipo() {
        return "Notebook";
    }

    @Override
    public double calcularCostoGarantia() {
        return calcularPrecioEstimado()*0.10;
    }
}

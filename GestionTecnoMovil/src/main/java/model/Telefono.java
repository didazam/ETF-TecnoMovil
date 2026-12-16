package model;

public class Telefono extends Dispositivo implements Garantizable{

    private String tipoCertificacion;
    private int CantMpx;

    public Telefono(String codigo,String marca, String modelo, double pulgadaPantalla, int almacenamiento, int capacidadBateria, int memoriaRam, String estadoDispositivo,Sucursal sucursal, int cantMpx, String tipoCertificacion) {
        super(codigo,marca, modelo, pulgadaPantalla, almacenamiento, capacidadBateria, memoriaRam,estadoDispositivo,sucursal);
        this.setCantMpx(cantMpx);
        this.setTipoCertificacion(tipoCertificacion);
    }

    public String getTipoCertificacion() {
        return tipoCertificacion;
    }

    public void setTipoCertificacion(String tipoCertificacion) {
        if (tipoCertificacion == null) {
            throw new IllegalArgumentException("selecciona el tipo de certificado");
        }
        this.tipoCertificacion = tipoCertificacion;
    }

    public int getCantMpx() {
        return CantMpx;
    }

    public void setCantMpx(int cantMpx) {
        if(cantMpx >= 8 && cantMpx <= 200){
            this.CantMpx = cantMpx;
        }
        else{
            throw new IllegalArgumentException("La cantidad de megapixeles debe estar entre 8 y 200");
        }
    }

    @Override
    public double calcularPrecioEstimado() {
        return 180000 + this.getAlmacenamiento() * 500 + (this.getTipoCertificacion().equalsIgnoreCase("ip67") ? 25000 : (this.getTipoCertificacion().equalsIgnoreCase("ip68") ? 45000 : 0)) + (this.getCantMpx()>50 ? 20000 : 0);
    }

    @Override
    public String getTipo() {
        return "Telefono";
    }

    @Override
    public double calcularCostoGarantia() {
        return calcularPrecioEstimado()*0.12;
    }
}

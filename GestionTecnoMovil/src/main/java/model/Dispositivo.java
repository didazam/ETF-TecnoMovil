package model;

public abstract class Dispositivo{
    private String codigo;
    private String marca;
    private String modelo;
    private double pulgadaPantalla;
    private int capacidadBateria;
    private int almacenamiento;
    private int memoriaRam;
    private String estadoDispositivo;
    private Sucursal sucursal;

    public Dispositivo(String codigo, String marca, String modelo, double pulgadaPantalla, int almacenamiento, int capacidadBateria, int memoriaRam,String estadoDispositivo, Sucursal sucursal) {
        this.setCodigo(codigo);
        this.setMarca(marca);
        this.setModelo(modelo);
        this.setPulgadaPantalla(pulgadaPantalla);
        this.setAlmacenamiento(almacenamiento);
        this.setCapacidadBateria(capacidadBateria);
        this.setMemoriaRam(memoriaRam);
        this.setEstadoDispositivo(estadoDispositivo);
        this.setSucursal(sucursal);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo.isEmpty() || codigo == null) {
            throw new IllegalArgumentException("El codigo debe tener 7 caracteres (ej: TB-1025).");
        }
        this.codigo = codigo;
    }

    public String getEstadoDispositivo() {
        return estadoDispositivo;
    }

    public void setEstadoDispositivo(String estadoDispositivo) {
        if (estadoDispositivo == null) {
            throw new IllegalArgumentException("Sellecione un estado dispositivo");
        }
        this.estadoDispositivo = estadoDispositivo;
    }
    public Sucursal getSucursal() {
        return sucursal;
    }
    public void setSucursal(Sucursal sucursal) {
        if (sucursal == null) {
            throw new IllegalArgumentException("Debe seleccionar una sucursal.");
        }
        this.sucursal = sucursal;
    }
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("Marca no puede estar vacio.");
        }
        this.marca = marca;

    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("Modelo no puede estar vacio.");
        }
        this.modelo = modelo;
    }



    public double getPulgadaPantalla() {
        return pulgadaPantalla;
    }

    public void setPulgadaPantalla(double pulgadaPantalla) {
        if (pulgadaPantalla < 4 || pulgadaPantalla > 18) {
            throw new IllegalArgumentException("Pulgada de la pantalla debe estar entre 4 y 18 pulgadas.");
        }
        this.pulgadaPantalla = pulgadaPantalla;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        if (almacenamiento != 64 &&
                almacenamiento != 128 && almacenamiento != 256 &&
                almacenamiento != 512 && almacenamiento != 1024 &&
                almacenamiento != 2048) {
            throw new IllegalArgumentException("Almacenamiento debe ser 64 o 128 o 256 o 512 o 1024 o 2048.");
        }
        this.almacenamiento = almacenamiento;
    }

    public int getCapacidadBateria() {
        return capacidadBateria;
    }

    public void setCapacidadBateria(int capacidadBateria) {
        if (capacidadBateria < 2000 || capacidadBateria > 15000){
            throw new IllegalArgumentException("Capacidad de bateria debe estar entre 2000 y 15000 mAh.");
        }
        this.capacidadBateria = capacidadBateria;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        if (memoriaRam != 4 && memoriaRam != 8 && memoriaRam != 12 && memoriaRam != 16 &&  memoriaRam != 32 && memoriaRam != 64) {
            throw new IllegalArgumentException("Memoria ram debe ser 4 o 8 o 12 o 16 o 32 o 64");
        }
        this.memoriaRam = memoriaRam;
    }
   public abstract double calcularPrecioEstimado();
    public abstract String getTipo();
    public String getCodigoSucursal() {
        return sucursal.getCodigo();
    }

}

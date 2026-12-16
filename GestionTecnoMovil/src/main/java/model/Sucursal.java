package model;

public class Sucursal {
    private String codigo;
    private String nombre;
    private String direccion;
    private String telefono;

    public Sucursal(String codigo, String nombre, String direccion, String telefono) {
        this.setCodigo(codigo);
        this.setNombre(nombre);
        this.setDireccion(direccion);
        this.setTelefono(telefono);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo==null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre==null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if(direccion==null || direccion.trim().isEmpty()){
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }
        this.direccion = direccion.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono==null || telefono.trim().isEmpty()){
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        this.telefono = telefono.trim();
    }
}

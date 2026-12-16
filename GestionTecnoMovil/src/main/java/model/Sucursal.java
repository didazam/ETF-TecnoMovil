package model;

public class Sucursal {
    private String codigo;
    private String nombre;
    private String ciudad;
    private String telefono;

    public Sucursal(String codigo, String nombre, String ciudad, String telefono) {
        this.setCodigo(codigo);
        this.setNombre(nombre);
        this.setCiudad(ciudad);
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

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if(ciudad==null || ciudad.trim().isEmpty()){
            throw new IllegalArgumentException("La ciudad no puede estar vacía.");
        }
        this.ciudad = ciudad.trim();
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
    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + ciudad + ")";
    }
}

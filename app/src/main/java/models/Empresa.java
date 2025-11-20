package models;

public class Empresa {
    private int id;
    private String nombre;
    private String telefono;
    private String domicilio;
    private String observaciones;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    private String contacto;
    private String abreviatura;
    public Empresa(){
    }
    public Empresa(int id, String nombre, String telefono, String domicilio, String observaciones, String contacto, String abreviatura){
        this.id=id;
        this.nombre=nombre;
        this.telefono=telefono;
        this.domicilio=domicilio;
        this.observaciones=observaciones;
        this.contacto=contacto;
        this.abreviatura=abreviatura;
    }
}

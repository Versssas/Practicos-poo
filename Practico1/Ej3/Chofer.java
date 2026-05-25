package Practico1.Ej3;

public class Chofer {
    private Colectivo colectivo;
    private String nombre;
    private String apellido;
    private String DNI;

    public Chofer(Colectivo c, String nombre, String apellido, String dni){
        this.colectivo = c;
        this.nombre = nombre;
        this.apellido = apellido;
        this.DNI = dni;
    }

    public Colectivo getColectivo() { return colectivo; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDNI() { return DNI; }

    public void setColectivo(Colectivo colectivo) { this.colectivo = colectivo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setDNI(String DNI) { this.DNI = DNI; }
}

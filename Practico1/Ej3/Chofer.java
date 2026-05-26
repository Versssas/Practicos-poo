package Practico1.Ej3;
import Practico3.Ej2.Frecuencia;
import java.util.Date;

public class Chofer implements Frecuencia{
    private Colectivo colectivo;
    private String nombre;
    private String apellido;
    private String DNI;
    private int millas;
    private Date fechaUltimoViaje;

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

    public int millas(){
        return this.millas;
    }
    public Date ultimoViaje(){
        return this.fechaUltimoViaje;
    }
}

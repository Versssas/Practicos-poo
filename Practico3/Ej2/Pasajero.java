package Practico3.Ej2;
import java.util.Date;

public class Pasajero implements Frecuencia{
    private String nombre;
    private int millas;
    private Date fechaUltimoViaje;

    public Pasajero(String n, int m, Date f){
        this.nombre = n; this.millas = m; this.fechaUltimoViaje = f;
    }
    @Override
    public int millas() {
        return this.millas;
    }

    @Override
    public Date ultimoViaje(){
        return this.fechaUltimoViaje;
    }
}

package Practico3.Ej2;
import java.util.Date;

public class Vehiculo implements Frecuencia{


    private int millas;
    private Date fechaUltimoViaje;

    public Vehiculo(String p, int m, Date f){
        this.millas = m; this.fechaUltimoViaje = f;
    }

    public int millas(){
        return this.millas;
    }

    public Date ultimoViaje(){
        return this.fechaUltimoViaje;
    }
}

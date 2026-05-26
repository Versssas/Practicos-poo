package Practico1.Ej3;
import Practico3.Ej2.Frecuencia;
import java.util.Date;

public class Colectivo implements Frecuencia {
    private String patente;
    private String modelo;
    private int cantPasajeros;
    private double kilometraje;
    private int millas;
    private Date fechaUltimoViaje;

    public Colectivo(String patente, String modelo, int cantPasajeros){
        this.patente = patente;
        this.modelo = modelo;
        this.cantPasajeros = cantPasajeros;
        this.kilometraje = 0;
    }

    public String getPatente() { return patente; }
    public String getModelo() { return modelo; }
    public int getCantPasajeros() { return cantPasajeros; }
    public double getKilometraje() { return kilometraje; }

    public void setPatente(String patente) { this.patente = patente; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setCantPasajeros(int cantPasajeros) { this.cantPasajeros = cantPasajeros; }
    public void setKilometraje(double kilometraje) { this.kilometraje = kilometraje; }

    public void updateKms(double kms){
        this.kilometraje += kms;
    }

    public int millas(){
        return this.millas;
    }
    public Date ultimoViaje(){
        return this.fechaUltimoViaje;
    }
    
}

package Practico1.Ej2;
import java.util.Date;


public class CajaDeAhorro extends CuentaBancaria {
    private double maxExtracciones;
    private int cantExtracciones;  
    
    public double getMaxExtracciones() { return maxExtracciones; }
    public int getCantExtracciones() { return cantExtracciones; }

    public void setMaxExtracciones(double maxExtracciones) { this.maxExtracciones = maxExtracciones; }
    public void setCantExtracciones(int cantExtracciones) { this.cantExtracciones = cantExtracciones; }
    
    public CajaDeAhorro(Persona titular, double saldo, Date fechaApertura) {
        super(titular, saldo, fechaApertura);
        this.maxExtracciones = 5;
        this.cantExtracciones = 0;
        this.limiteMinimo = 10;
    }
    public void extraer(double monto){
        if (cantExtracciones < maxExtracciones){
            super.extraer(monto);
            cantExtracciones++;
        }else {
            System.out.println("Limite de extracciones alcanzado.");
        }
    }

    public void ResetExtracciones(){
        cantExtracciones=0;
    }
}


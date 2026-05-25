package Practico1.Ej2;
import java.util.Date;

public class CuentaCorriente extends CuentaBancaria {
    public CuentaCorriente(Persona titular, double saldo, Date fechaApertura){
        super(titular, saldo, fechaApertura);
        this.limiteMinimo = -150;
    }

}

package Practico1.Ej2;

import java.util.Date;
import java.util.ArrayList;

public abstract class CuentaBancaria {
    protected Persona titular;
    protected double saldo;
    protected Date fechaApertura;
    protected ArrayList<Transaccion> transacciones;
    protected double limiteMinimo;

    public CuentaBancaria(Persona titular, double saldo, Date fechaApertura){
        this.titular = titular;
        this.saldo = saldo;
        this.fechaApertura = fechaApertura;
        transacciones = new ArrayList<Transaccion>();
    };

    public void setSaldo(double saldo){this.saldo = saldo;}
    public void setTitular(Persona titular){this.titular = titular;}
    public void setFechaApertura(Date fecha){this.fechaApertura = fecha;}
    public void agregarTransaccion(Transaccion t){
        transacciones.add(t);
    }

    public double getSaldo(){return this.saldo;}
    public Persona getTitular(){return this.titular;}
    public Date getFechaApertura(){return this.fechaApertura;}
    public ArrayList<Transaccion> getTransacciones(){return this.transacciones;}

    public void extraer(double monto){
        if (saldo - monto >= limiteMinimo){
            saldo -= monto;
            agregarTransaccion(new Transaccion(new Date(), monto, TipoTransaccion.EXTRACCION));
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public void depositar (double monto){
        saldo += monto;
        agregarTransaccion(new Transaccion(new Date(), monto, TipoTransaccion.DEPOSITO));
    }

}

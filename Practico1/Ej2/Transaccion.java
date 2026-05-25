package Practico1.Ej2;

import java.util.Date;

public class Transaccion {
    private Date fecha;
    private double monto;
    private TipoTransaccion tipo;

    public Transaccion(Date fecha, double monto, TipoTransaccion tipo) {
        this.fecha = fecha;
        this.monto = monto;
        this.tipo = tipo;
    }

    public Date getFecha() { return fecha; }
    public double getMonto() { return monto; }
    public TipoTransaccion getTipo() { return tipo; }

    public void setFecha(Date fecha) { this.fecha = fecha; }
    public void setMonto(double monto) { this.monto = monto; }
    public void setTipo(TipoTransaccion tipo) { this.tipo = tipo; }

    public String toString() {
        return tipo + " - Monto: " + monto + " - Fecha: " + fecha;
    }
}

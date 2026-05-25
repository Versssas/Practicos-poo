package Practico2.Ej1;

import java.util.Date;
import java.util.ArrayList;

public class Reserva {
    private Cliente cliente;
    private Date fecha;
    private ArrayList<Plato> platos;

    public Reserva(Cliente cliente, java.util.Date fecha, ArrayList<Plato> platos){
        this.cliente = cliente; this.fecha = fecha; this.platos = platos;
    }

    public Reserva(Cliente cliente, Date fecha, Plato plato){
        this.platos = new ArrayList<Plato>();
        this.cliente = cliente; this.fecha = fecha; this.platos.add(plato);
    }



    public Cliente getCliente() { return cliente; }
    public Date getFecha() { return fecha; }
    public ArrayList<Plato> getPlatos() { return platos; }

    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public void setPlatos(ArrayList<Plato> platos) { this.platos = platos; }
}

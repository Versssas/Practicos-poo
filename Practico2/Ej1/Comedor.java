package Practico2.Ej1;

import java.util.Date;
import java.util.ArrayList;

public class Comedor {
    private ArrayList<Reserva> reservas;
    private String direccion;
    private String instagram;

    public Comedor(String direccion,String instagram){
        this.reservas = new ArrayList<Reserva>();
        this.direccion = direccion;
        this.instagram = instagram;
    }

    public ArrayList<Reserva> getReservas() { return reservas; }
    public String getDireccion() { return direccion; }
    public String getInstagram() { return instagram; }

    public void setReservas(ArrayList<Reserva> reservas) { this.reservas = reservas; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setInstagram(String instagram) { this.instagram = instagram; }

    public void agregarReserva(Cliente cliente, Plato plato){
        this.reservas.add(new Reserva(cliente, new Date() ,plato));
    }

    public void agregarReserva(Cliente cliente, ArrayList<Plato> platos){
        this.reservas.add(new Reserva(cliente, new Date(), platos));
    }

    public double sumaPlatos(ArrayList<Plato> platos){
        double suma = 0;
        for (Plato p : platos){
            suma += p.getPrecio();
        }
        return suma;
    }

    public double valorReserva(Reserva reserva){
        double suma = sumaPlatos(reserva.getPlatos());
        suma = suma * (1 - reserva.getCliente().getDescuento());
        if (reserva.getPlatos().size() > 1){
            suma = suma * (1 - 0.05);
        }
        return suma;
    }

    public int totalPlatosReservados(){
        int total = 0;
        for (Reserva r : reservas){
            total += r.getPlatos().size();
        }
        return total;
    }

    public double totalValorReservas(){
        double total = 0;
        for (Reserva r : reservas){
            total += valorReserva(r);
        }
        return total;
    }

    public Reserva reservaMasPlatos(){
        Reserva masPlatos = reservas.get(0);
        for (Reserva r : reservas){
            if (r.getPlatos().size() > masPlatos.getPlatos().size()){
            masPlatos = r;
            }
        }
        return masPlatos;
    }
}
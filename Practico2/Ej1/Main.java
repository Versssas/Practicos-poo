package Practico2.Ej1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Clientes
        Alumno alumno = new Alumno("Juan", "Perez", "12345678");
        Profesor profesor = new Profesor("Maria", "Lopez", "87654321");

        // Platos
        Plato p1 = new Plato("Arroz con pollo", 500.0, DiaSemana.LUNES);
        Plato p2 = new Plato("Milanesa con pure", 600.0, DiaSemana.MARTES);
        Plato p3 = new Plato("Fideos con tuco", 450.0, DiaSemana.MIERCOLES);

        // Comedor
        Comedor comedor = new Comedor("Av. Rivadavia 1234", "@comedorunnoba");

        // Reserva de un solo plato
        comedor.agregarReserva(alumno, p1);

        // Reserva de varios platos
        ArrayList<Plato> varios = new ArrayList<Plato>();
        varios.add(p1);
        varios.add(p2);
        varios.add(p3);
        comedor.agregarReserva(profesor, varios);

        // Probamos los métodos
        System.out.println("Total platos reservados: " + comedor.totalPlatosReservados());
        System.out.println("Total valor reservas: " + comedor.totalValorReservas());
        System.out.println("Reserva con más platos: " + comedor.reservaMasPlatos().getPlatos().size() + " platos");
    }
}
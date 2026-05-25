package Practico1.Ej2;

import java.util.Date;

public class Main{
    public static void main(String[] args){
        Persona p = new Persona("Pedro", "Perez", "123456", "2477123456");
        CajaDeAhorro Caja = new CajaDeAhorro(p, 1000, new Date());
        Caja.depositar(400);
        System.out.println(Caja.getSaldo());
        Caja.extraer(200);
        System.out.println(Caja.getSaldo());
    }
}    


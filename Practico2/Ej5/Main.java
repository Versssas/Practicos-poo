package Practico2.Ej5;

public class Main {
    public static void main(String[] args) {
        Fabrica fabrica = new FabricaVictoriana();
        Silla silla = fabrica.crearSilla();
        Sofa sofa = fabrica.crearSofa();
        Mesilla mesilla = fabrica.crearMesilla();
        silla.describir();
        sofa.describir();
        mesilla.describir();
    }
}

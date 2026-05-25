package Practico2.Ej5;

public class FabricaModerna extends Fabrica {
    public Silla crearSilla() {
        return new SillaModerna();
    }

    public Sofa crearSofa(){
        return new SofaModerno();
    }

    public Mesilla crearMesilla(){
        return new MesillaModerna();
    }
}

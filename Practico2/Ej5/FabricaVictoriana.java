package Practico2.Ej5;

public class FabricaVictoriana extends Fabrica {
    public Silla crearSilla() { return new SillaVictoriana(); }
    public Sofa crearSofa() { return new SofaVictoriano(); }
    public Mesilla crearMesilla() { return new MesillaVictoriana(); }
}

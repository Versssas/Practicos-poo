package Practico2.Ej5;

public class FabricaArtDeco extends Fabrica {
    public Silla crearSilla() { return new SillaArtDeco(); }
    public Sofa crearSofa() { return new SofaArtDeco(); }
    public Mesilla crearMesilla() { return new MesillaArtDeco(); }
}

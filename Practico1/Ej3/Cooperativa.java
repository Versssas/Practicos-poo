package Practico1.Ej3;

import java.util.ArrayList;

public class Cooperativa {
    private ArrayList<Chofer> choferes;

    public Cooperativa(Chofer c){
        choferes = new ArrayList<Chofer>();
        choferes.add(c);
    }
    
    public Chofer realizarViaje(int cantPasajeros, float cantKms){
        for (Chofer c : choferes){
            if (c.getColectivo().getCantPasajeros() > cantPasajeros){
                c.getColectivo().updateKms(cantKms);
                return c;
            }
        }
        return null;
    }

    public Colectivo mayorKilometro(){
        Colectivo mayorkms = choferes.get(0).getColectivo();
        for (Chofer c : choferes){
            if (c.getColectivo().getKilometraje() > mayorkms.getKilometraje()) {
                mayorkms = c.getColectivo() ;
            }
        }
        return mayorkms;
    }
}

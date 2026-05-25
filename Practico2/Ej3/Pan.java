package Practico2.Ej3;

public abstract class Pan {

    public void producir(){
    comprobarTemperatura();
    prepararAguaYSal();
    prepararLevadura();
    agregarAguaYMezclar();
    agregarHarina();
    amasar();
    dejarReposar();
    cortarMasa();
    ponerAlHorno();
    }

    public abstract void agregarHarina();

    public void comprobarTemperatura() { System.out.println("Comprobando temperatura..."); }
    public void prepararAguaYSal() { System.out.println("Preparando agua con sal..."); }
    public void prepararLevadura() { System.out.println("Preparando levadura..."); }
    public void agregarAguaYMezclar() { System.out.println("Agregando agua y mezclando..."); }
    public void amasar() { System.out.println("Amasando..."); }
    public void dejarReposar() { System.out.println("Dejando reposar..."); }
    public void cortarMasa() { System.out.println("Cortando la masa..."); }
    public void ponerAlHorno() { System.out.println("Llevando al horno..."); }
}


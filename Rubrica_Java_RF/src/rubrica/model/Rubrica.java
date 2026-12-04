package rubrica.model;

import java.util.Vector;

public class Rubrica {

    private Vector<Persona> persone;

    public Rubrica() {
        this.persone = new Vector<>();
    }

    public void aggiungi(Persona p){
        this.persone.add(p);
    }

    public void modifica(Persona oldP, Persona newP){
        int index = this.persone.indexOf(oldP);
        if (index != -1){
            this.persone.set(index, newP);
        }
    }

    public void elimina(Persona p){
        this.persone.removeElement(p);
    }

    public Vector<Persona> getPersone() {
        return new Vector<Persona>(this.persone);
    }

}

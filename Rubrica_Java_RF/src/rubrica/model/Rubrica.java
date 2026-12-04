package rubrica.model;

import java.util.Vector;

import rubrica.persistence.RubricaStorage;

public class Rubrica {

    private Vector<Persona> persone;
    private final RubricaStorage storage;

    public Rubrica() {
        this(new RubricaStorage());
    }

    public Rubrica(RubricaStorage storage) {
        this.storage = storage;
        this.persone = this.storage.carica();
    }

    public void aggiungi(Persona p){
        this.persone.add(p);
        this.storage.salva(this.persone);
    }

    public void modifica(Persona oldP, Persona newP){
        int index = this.persone.indexOf(oldP);
        if (index != -1){
            this.persone.set(index, newP);
            this.storage.salva(this.persone);
        }
    }

    public void elimina(Persona p){
        boolean hasBeenRemoved = this.persone.removeElement(p);
        if (hasBeenRemoved){
            this.storage.salva(this.persone);
        }

    }

    public Vector<Persona> getPersone() {
        return new Vector<Persona>(this.persone);
    }

}

package rubrica.persistence;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.Vector;

import rubrica.model.Persona;

public class RubricaStorage {

    private final File file;

    public RubricaStorage(String path) {
        this.file = new File(path);
    }

    public RubricaStorage() {
        this.file = new File("informazioni.txt");
    }

    public Vector<Persona> carica(){
        Vector<Persona> lista = new Vector<>();
        if (!this.file.exists()){
            return lista;
        }

        try (Scanner scanner = new Scanner(this.file, StandardCharsets.UTF_8)){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine().trim();
                if(line.isBlank()){
                    continue;
                }
                String[] campi = line.split(";", -1);
                if (campi.length == 5){
                    String nome = campi[0].trim();
                    String cognome = campi[1].trim();
                    String indirizzo = campi[2].trim();
                    String telefono = campi[3].trim();

                    String etaString = campi[4].trim();
                    int eta;
                    try {
                        eta = Integer.parseInt(etaString);
                    } catch (NumberFormatException e) {
                        continue;
                    }

                    lista.add(new Persona(nome, cognome, indirizzo, telefono, eta));
                }
            }

            return lista;
        } catch (IOException e) {
            return lista;
        }
    }

    public void salva(Vector<Persona> persone){
        try (PrintStream pS = new PrintStream(this.file, StandardCharsets.UTF_8)){
            for(Persona p : persone){
                pS.println(p.getNome()+';'+p.getCognome()+';'+p.getIndirizzo()+';'+p.getTelefono()+';'+p.getEta());
            }
        } catch (IOException e) {
            System.err.println("File not found!");
            return;
        }
    }

}

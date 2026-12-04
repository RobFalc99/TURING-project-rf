package rubrica.persistence;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import java.util.Vector;

import rubrica.model.Persona;

public class RubricaStorage {

    private final File dir;

    public RubricaStorage(String dirPath) {
        this.dir = new File(dirPath);
    }

    public RubricaStorage() {
        this("informazioni");
    }

    public Vector<Persona> carica(){
        Vector<Persona> lista = new Vector<>();

        if (!this.dir.exists() || !this.dir.isDirectory()){
            return lista;
        }

        File[] files = this.dir.listFiles((d, name) -> name.toLowerCase().endsWith(".txt"));
        if (files == null) {
            return lista;
        }
        Arrays.sort(files, Comparator.comparing(File::getName));

        for (File file : files){
            try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)){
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
            } catch (IOException e) {
                continue;
            }
        }

        return lista;

    }

    public void salva(Vector<Persona> persone){
        if (!this.dir.exists()){
            this.dir.mkdirs();
        }
        File[] vecchi = this.dir.listFiles((d, name) -> name.toLowerCase().endsWith(".txt"));
        if (vecchi != null) {
            for (File f : vecchi) {
                f.delete();
            }
        }

        for (Persona p : persone){
            File target = new File(this.dir, p.getNome() + "-" + p.getCognome() + ".txt");
            try (PrintStream pS = new PrintStream(target, StandardCharsets.UTF_8)){
                pS.println(p.getNome()+';'+p.getCognome()+';'+p.getIndirizzo()+';'+p.getTelefono()+';'+p.getEta());
            } catch (IOException e) {
                System.err.println("Errore in scrittura file!");
            }

        }
    }

}

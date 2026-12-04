package rubrica.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Utente {

    private String username;
    private String passwordHash;

    public Utente(String username, String passwordInChiaro) {
        this.username = username;
        this.passwordHash = hash(passwordInChiaro);
    }

    public String getUsername(){
        return username;
    }

    public boolean verificaPassword(String password) {
        if (password == null) return false;
        return this.passwordHash.equals(hash(password));
    }

    private static String hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 non disponibile", e);
        }
    }

}

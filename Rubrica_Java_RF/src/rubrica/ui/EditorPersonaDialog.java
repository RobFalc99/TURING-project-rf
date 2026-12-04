package rubrica.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JToolBar;

import rubrica.model.Persona;

public class EditorPersonaDialog extends JDialog{

    private JTextField nomeField;
    private JTextField cognomeField;
    private JTextField indirizzoField;
    private JTextField telefonoField;
    private JTextField etaField;

    private Persona risultato = null;

    public EditorPersonaDialog(Frame owner, Persona personaDaModificare) {
        super(owner, personaDaModificare == null ? "Nuova Persona" : "Modifica Persona", true);

        setLayout(new BorderLayout(10, 10));
        this.nomeField = new JTextField(20);
        this.cognomeField = new JTextField(20);
        this.indirizzoField = new JTextField(20);
        this.telefonoField = new JTextField(20);
        this.etaField = new JTextField(20);

        if(personaDaModificare != null){
            this.nomeField.setText(personaDaModificare.getNome());
            this.cognomeField.setText(personaDaModificare.getCognome());
            this.indirizzoField.setText(personaDaModificare.getIndirizzo());
            this.telefonoField.setText(personaDaModificare.getTelefono());
            this.etaField.setText(String.valueOf(personaDaModificare.getEta()));
        }

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12 ,0 ,12));

        formPanel.add(new JLabel("Nome:"));
        formPanel.add(nomeField);

        formPanel.add(new JLabel("Cognome:"));
        formPanel.add(cognomeField);

        formPanel.add(new JLabel("Indirizzo:"));
        formPanel.add(indirizzoField);

        formPanel.add(new JLabel("Telefono:"));
        formPanel.add(telefonoField);

        formPanel.add(new JLabel("Età:"));
        formPanel.add(etaField);

        add(formPanel, BorderLayout.CENTER);

        //JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton salvaBtn = new JButton("SALVA", IconHelpers.caricaIcona("/resources/salva.png"));
        JButton annullaBtn = new JButton("ANNULLA", IconHelpers.caricaIcona("/resources/annulla.png"));

        salvaBtn.setToolTipText("Salva modifiche");
        salvaBtn.setFocusable(false);

        annullaBtn.setToolTipText("Annulla modifiche");
        annullaBtn.setFocusable(false);

        toolBar.add(salvaBtn);
        toolBar.add(annullaBtn);

        this.add(toolBar, BorderLayout.NORTH);

        //Listeners
        annullaBtn.addActionListener(e ->{
            risultato = null;
            dispose();
        });
        salvaBtn.addActionListener(e -> salva());

        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void salva(){
        String nome = this.nomeField.getText().trim();
        String cognome = this.cognomeField.getText().trim();
        String indirizzo = this.indirizzoField.getText().trim();
        String telefono = this.telefonoField.getText().trim();
        String etaString = this.etaField.getText().trim();

        if(nome.isBlank() || cognome.isBlank() || indirizzo.isBlank() || telefono.isBlank() || etaString.isBlank()){
            JOptionPane.showMessageDialog(this, "Compila tutti i campi !");
            return;
        }

        int eta;

        try{
            eta = Integer.parseInt(etaString);
            if (eta <= 0){
                JOptionPane.showMessageDialog(this, "Campo età non può essere negativo!");
                return;
            }
        }catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Campo età non formattato correttamente!");
            return;
        }

        this.risultato = new Persona(nome, cognome, indirizzo, telefono, eta);
        dispose();
    }

    public Persona getRisultato() {
        return risultato;
    }

}

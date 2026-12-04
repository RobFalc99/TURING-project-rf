package rubrica.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToolBar;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import rubrica.model.Persona;
import rubrica.model.Rubrica;

public class RubricaFrame extends JFrame{

    private final Rubrica rubrica;
    private final DefaultTableModel tableModel;
    private final JTable table;

    public RubricaFrame(){
        super("Rubrica Telefonica");
        this.rubrica = new Rubrica();
        setLayout(new BorderLayout(10, 10));

        String[] colonne = {"Nome", "Cognome", "Telefono"};
        this.tableModel = new DefaultTableModel(colonne, 0) {
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };

        this.table = new JTable(this.tableModel);
        this.table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(this.table), BorderLayout.CENTER);

        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton nuovoBtn = new JButton("Nuovo", IconHelpers.caricaIcona("/resources/nuovo.png"));
        JButton modificaBtn = new JButton("Modifica", IconHelpers.caricaIcona("/resources/modifica.png"));
        JButton eliminaBtn = new JButton("Elimina", IconHelpers.caricaIcona("/resources/elimina.png"));

        nuovoBtn.setToolTipText("Aggiungi una nuova persona");
        nuovoBtn.setFocusable(false);
        modificaBtn.setToolTipText("Modifica la persona selezionata");
        modificaBtn.setFocusable(false);
        eliminaBtn.setToolTipText("Elimina la persona selezionata");
        eliminaBtn.setFocusable(false);

        toolBar.add(nuovoBtn);
        toolBar.add(modificaBtn);
        toolBar.add(eliminaBtn);

        this.add(toolBar, BorderLayout.NORTH);

        //Listeners
        nuovoBtn.addActionListener(e -> this.nuovaPersonaInRubrica());
        modificaBtn.addActionListener(e -> this.modificaPersonaInRubrica());
        eliminaBtn.addActionListener(e -> this.eliminaPersonaInRubrica());

        this.aggiornaTabellaRubrica();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);

    }

    private void aggiornaTabellaRubrica(){
        tableModel.setRowCount(0);

        for (Persona p : rubrica.getPersone()){
            tableModel.addRow(new Object[]{p.getNome(), p.getCognome(), p.getTelefono()});
        }
    }

    private void nuovaPersonaInRubrica(){
        EditorPersonaDialog dialog = new EditorPersonaDialog(this, null);
        dialog.setVisible(true);

        Persona p = dialog.getRisultato();

        if (p != null){
            rubrica.aggiungi(p);
            aggiornaTabellaRubrica();
        }
    }

    private void modificaPersonaInRubrica(){
        int row = table.getSelectedRow();

        if (row == -1){
            JOptionPane.showMessageDialog(this, "Seleziona una persona per modificarla!");
            return;
        }

        Persona oldP = rubrica.getPersone().get(row);

        EditorPersonaDialog dialog = new EditorPersonaDialog(this, oldP);
        dialog.setVisible(true);

        Persona risultato = dialog.getRisultato();

        if (risultato != null){
            rubrica.modifica(oldP, risultato);
            aggiornaTabellaRubrica();
        }
    }

    private void eliminaPersonaInRubrica(){
        int row = table.getSelectedRow();

        if (row == -1){
            JOptionPane.showMessageDialog(this, "Seleziona una persona per eliminarla!");
            return;
        }

        Persona selectedP = rubrica.getPersone().get(row);

        int scelta = JOptionPane.showConfirmDialog(this, "Eliminare la persona " + selectedP.getNome().toUpperCase() + " " + selectedP.getCognome().toUpperCase() + "?", "Conferma eliminazione", JOptionPane.YES_NO_OPTION);

        if (scelta == JOptionPane.YES_OPTION){
            rubrica.elimina(selectedP);
            aggiornaTabellaRubrica();
        }
    }

}

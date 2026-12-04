package rubrica.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import rubrica.model.Utente;

public class LoginFrame extends JFrame{

    private final Vector<Utente> utenti = new Vector<>();

    private final JTextField usernameField;
    private final JPasswordField passwordField;


    public LoginFrame(){
        super("Login - Rubrica");
        this.utenti.add(new Utente("admin", "admin"));

        setLayout(new BorderLayout(10, 10));

        JLabel infoLabel = new JLabel("Utente di test - username: admin, password: admin", SwingConstants.CENTER);
        infoLabel.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));
        this.add(infoLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));

        usernameField = new JTextField(18);
        passwordField = new JPasswordField(18);

        formPanel.add(new JLabel("Username: "));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Password: "));
        formPanel.add(passwordField);

        this.add(formPanel, BorderLayout.CENTER);

        JPanel buttoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton loginBtn = new JButton("LOGIN", IconHelpers.caricaIcona("/resources/login.png"));
        loginBtn.addActionListener(e -> eseguiLogin());

        this.getRootPane().setDefaultButton(loginBtn);

        buttoPanel.add(loginBtn);

        this.add(buttoPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
    }

    public void eseguiLogin(){
        String username = this.usernameField.getText().trim();
        String password = new String(this.passwordField.getPassword());

        boolean utenteTrovato = false;
        for (Utente u: this.utenti){
            if (u.getUsername().equals(username) && u.verificaPassword(password)){
                utenteTrovato = true;
                break;
            }
        }

        if (utenteTrovato){
            dispose();
            new RubricaFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Login errato");
            usernameField.setText("");
            passwordField.setText("");
        }
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RejestracjaUczniaLayouty extends JFrame {
    // Deklaracja komponentów formularza
    private JTextField txtImie;
    private JTextField txtNazwisko;
    private JTextField txtKlasa;
    private JTextField txtWiek;
    private JButton btnZapisz;
    private JButton btnWyczysc;
    private JLabel lblStatus;

    public RejestracjaUczniaLayouty() {
        // Ustawienia okna
        setTitle("Rejestracja ucznia (mieszane Layout Managers)");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JPanel panelNaglowka = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        panelNaglowka.setBackground(new Color(46, 136, 227));
        JLabel lblTytul = new JLabel("System rejestracji uczniów");
        lblTytul.setFont(new Font("Arial", Font.BOLD, 20));
        lblTytul.setForeground(Color.WHITE);
        panelNaglowka.add(lblTytul);
        add(panelNaglowka, BorderLayout.NORTH);

        JPanel panelFormularza = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormularza.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panelFormularza.setBackground(new Color(251, 210, 4));

        panelFormularza.add(new JLabel("Imię:"));
        txtImie = new JTextField();
        panelFormularza.add(txtImie);

        panelFormularza.add(new JLabel("Nazwisko:"));
        txtNazwisko = new JTextField();
        panelFormularza.add(txtNazwisko);

        panelFormularza.add(new JLabel("Klasa:"));
        txtKlasa = new JTextField();
        panelFormularza.add(txtKlasa);

        panelFormularza.add(new JLabel("Wiek:"));
        txtWiek = new JTextField();
        panelFormularza.add(txtWiek);

        add(panelFormularza, BorderLayout.CENTER);

        JPanel dolnyPanel = new JPanel();
        dolnyPanel.setLayout(new BoxLayout(dolnyPanel, BoxLayout.Y_AXIS));
        dolnyPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 10, 20));

        JPanel wierszPrzyciskow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnZapisz = new JButton("Zapisz ucznia");
        btnWyczysc = new JButton("Wyczyść formularz");
        wierszPrzyciskow.add(btnZapisz);
        wierszPrzyciskow.add(btnWyczysc);

        JPanel wierszStatusu = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 5));
        lblStatus = new JLabel("Gotowy – wypełnij formularz");
        lblStatus.setForeground(Color.GRAY);
        wierszStatusu.add(lblStatus);

        dolnyPanel.add(wierszPrzyciskow);
        dolnyPanel.add(wierszStatusu);

        add(dolnyPanel, BorderLayout.SOUTH);

        btnZapisz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String imie = txtImie.getText().trim();
                String nazwisko = txtNazwisko.getText().trim();
                String nazwaKlasy = txtKlasa.getText().trim();
                String wiekTekst = txtWiek.getText().trim();

                if (imie.isEmpty() || nazwisko.isEmpty() || nazwaKlasy.isEmpty() || wiekTekst.isEmpty()) {
                    lblStatus.setForeground(Color.RED);
                    lblStatus.setText("Błąd: Wypełnij wszystkie pola!");
                    return;
                }

                try {
                    int wiek = Integer.parseInt(wiekTekst);
                    if (wiek < 6 || wiek > 20) {
                        lblStatus.setForeground(Color.RED);
                        lblStatus.setText("Błąd: Wiek musi być w zakresie 6-20!");
                        return;
                    }
                    lblStatus.setForeground(new Color(0, 128, 0));
                    lblStatus.setText("Zapisano: " + imie + " " + nazwisko + ", klasa: " + nazwaKlasy + ", wiek: " + wiek);
                } catch (NumberFormatException ex) {
                    lblStatus.setForeground(Color.RED);
                    lblStatus.setText("Błąd: Wiek musi być liczbą!");
                }
            }
        });

        btnWyczysc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtImie.setText("");
                txtNazwisko.setText("");
                txtKlasa.setText("");
                txtWiek.setText("");
                lblStatus.setForeground(Color.GRAY);
                lblStatus.setText("Formularz wyczyszczony");
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {new RejestracjaUczniaLayouty();}
}
import javax.swing.*;
import java.awt.event.ActionListener;

public class LicznikView extends JFrame {

    private JTextField liczbaField = new JTextField(10);
    private JButton obliczButton = new JButton("Oblicz");
    private JLabel wynikLabel = new JLabel("Wynik: ");

    public LicznikView() {
        super("Kalkulator Kwadratu (MVC)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Liczba:"));
        panel.add(liczbaField);
        panel.add(obliczButton);
        panel.add(wynikLabel);

        this.add(panel);
    }

    // Pobranie tekstu z pola — kontroler sam zajmie się konwersją
    public String getLiczbaText() {
        return liczbaField.getText();
    }

    // Wyświetlenie wyniku
    public void setWynik(int wynik) {
        wynikLabel.setText("Wynik: " + wynik);
    }

    // Walidacja (Ćwiczenie 2) — komunikat błędu
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Błąd", JOptionPane.ERROR_MESSAGE);
    }

    // Listener dla przycisku
    public void addObliczListener(ActionListener listener) {
        obliczButton.addActionListener(listener);
    }
}

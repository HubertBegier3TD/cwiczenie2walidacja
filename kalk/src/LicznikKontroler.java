import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LicznikKontroler {

    private LicznikModel model;
    private LicznikView view;

    public LicznikKontroler(LicznikModel model, LicznikView view) {
        this.model = model;
        this.view = view;

        // Podłączamy przycisk Oblicz
        this.view.addObliczListener(new ObliczListener());
    }

    class ObliczListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String tekst = view.getLiczbaText();
                int liczba = Integer.parseInt(tekst);

                int wynik = model.obliczKwadrat(liczba);

                view.setWynik(wynik);

            } catch (NumberFormatException ex) {
                view.showError("Wprowadź poprawną liczbę całkowitą!");
            }
        }
    }
}

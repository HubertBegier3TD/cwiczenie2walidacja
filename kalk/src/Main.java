import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LicznikModel model = new LicznikModel();
            LicznikView view = new LicznikView();
            LicznikKontroler controller = new LicznikKontroler(model, view);

            view.setVisible(true);
        });
    }
}

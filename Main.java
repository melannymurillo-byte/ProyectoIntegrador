import modelo.GestorDescuentos;
import modelo.ReglaDescuento;
import vista.VentanaCafeteria;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        
        ReglaDescuento reglaCafeteria = monto -> (monto > 10.0) ? monto * 0.85 : monto;

        GestorDescuentos gestor = new GestorDescuentos(reglaCafeteria);

        
        SwingUtilities.invokeLater(() -> {
            VentanaCafeteria ventana = new VentanaCafeteria(gestor);
            ventana.setVisible(true);
        });
    }
}
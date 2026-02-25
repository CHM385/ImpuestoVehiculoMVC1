package app;

import controller.ImpuestoController;
import model.CalculadoraImpuestos;
import view.ImpuestoView;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ImpuestoView view = new ImpuestoView();
            CalculadoraImpuestos service = new CalculadoraImpuestos();
            new ImpuestoController(view, service);

            view.setLocationRelativeTo(null);
            view.setVisible(true);
        });
    }
}
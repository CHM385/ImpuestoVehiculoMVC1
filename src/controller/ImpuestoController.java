package controller;

import model.CalculadoraImpuestos;
import model.ImpuestoResultado;
import model.Vehiculo;
import view.ImpuestoView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ImpuestoController implements ActionListener {

    private final ImpuestoView view;
    private final CalculadoraImpuestos service;

    public ImpuestoController(ImpuestoView view, CalculadoraImpuestos service) {
        this.view = view;
        this.service = service;

        this.view.getBtnCalcular().addActionListener(this);
        this.view.getBtnLimpiar().addActionListener(this);
        this.view.getBtnSalir().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == view.getBtnCalcular()) {
            calcular();
        } else if (src == view.getBtnLimpiar()) {
            view.limpiarCampos();
        } else if (src == view.getBtnSalir()) {
            view.dispose();
        }
    }

    private void calcular() {
        try {
            String marcaModelo = view.getTxtMarcaModelo().getText().trim();
            int anio = Integer.parseInt(view.getTxtAnio().getText().trim());
            int cilindraje = Integer.parseInt(view.getTxtCilindraje().getText().trim());
            double avaluo = Double.parseDouble(view.getTxtAvaluo().getText().trim());

            if (marcaModelo.isEmpty()) throw new IllegalArgumentException("Marca y modelo es obligatorio.");
            if (anio < 1900) throw new IllegalArgumentException("Año inválido.");
            if (cilindraje <= 0) throw new IllegalArgumentException("Cilindraje inválido.");
            if (avaluo <= 0) throw new IllegalArgumentException("Avalúo comercial inválido.");

            // Combo viene como texto: PARTICULAR / PUBLICO
            Vehiculo.TipoUso tipoUso = Vehiculo.TipoUso.valueOf(
                    view.getCmbTipoUso().getSelectedItem().toString()
            );

            Vehiculo v = new Vehiculo(marcaModelo, anio, cilindraje, avaluo, tipoUso);
            ImpuestoResultado r = service.calcular(v);

            view.mostrarResultado(r);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view,
                    "Verifica que Año, Cilindraje y Avalúo sean numéricos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
                    ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
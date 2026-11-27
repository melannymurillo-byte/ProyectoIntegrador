package vista;

import modelo.GestorDescuentos;
import persistencia.ConexionBD;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaCafeteria extends JFrame {
    private JTextField txtMonto;
    private JButton btnCalcular;
    private JTextArea txtResultado;
    private GestorDescuentos gestor;

    public VentanaCafeteria(GestorDescuentos gestor) {
        this.gestor = gestor;
        inicializarComponentes();
        verificarConexionInicial();
    }

    private void inicializarComponentes() {
        setTitle("Gestión de Descuentos - Cafetería");
        setSize(450, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Contenedor intermedio principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel superior para entrada de datos
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JLabel lblMonto = new JLabel("Monto total del pedido ($):");
        txtMonto = new JTextField(10);
        btnCalcular = new JButton("Calcular Descuento");

        panelSuperior.add(lblMonto);
        panelSuperior.add(txtMonto);
        panelSuperior.add(btnCalcular);

        // Área de texto central con scroll
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(txtResultado);

        // Evento del botón (ActionListener)
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                procesarDescuento();
            }
        });

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private void verificarConexionInicial() {
        String estadoBD = ConexionBD.probarConexion();
        txtResultado.append(estadoBD);
        txtResultado.append("--------------------------------------------------\n");
    }

    private void procesarDescuento() {
        try {
            double monto = Double.parseDouble(txtMonto.getText().trim());
            if (monto < 0) {
                txtResultado.append("Error: El monto no puede ser negativo.\n");
                return;
            }

            // Aplica la lógica lambda inyectada en el gestor
            double totalFinal = gestor.calcularTotalConDescuento(monto);
            double ahorro = monto - totalFinal;

            txtResultado.append(String.format("Monto original: $%.2f\n", monto));
            txtResultado.append(String.format("Descuento aplicado: $%.2f\n", ahorro));
            txtResultado.append(String.format("Total a pagar: $%.2f\n", totalFinal));
            txtResultado.append("--------------------------------------------------\n");

        } catch (NumberFormatException ex) {
            txtResultado.append("Error: Ingrese un valor numérico válido.\n");
        }
    }
}
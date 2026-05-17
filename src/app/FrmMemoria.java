package app;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class FrmMemoria extends JFrame {

    private AdministradorMemoria admin;

    private JLabel lblDisponible;
    private JLabel lblUsada;
    private JLabel lblProcesos;
    private JTextField txtEspacio;
    private JButton btnAgregar;
    private JButton btnGenerar;
    private JTable tabla;
    private DefaultTableModel modelo;

    public FrmMemoria() {
        admin = new AdministradorMemoria();
        admin.generarBloques(6); // como el ejemplo

        setTitle("Simulador Memoria - First Fit");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        crearComponentes();
        actualizarTabla();
        actualizarLabels();
    }

    private void crearComponentes() {

        JPanel panelTop = new JPanel(new GridLayout(3, 2, 10, 10));
        panelTop.setBorder(new EmptyBorder(10, 10, 10, 10));

        lblDisponible = new JLabel("Memoria disponible: 0 MB");
        lblUsada = new JLabel("Memoria en uso: 0 MB");
        lblProcesos = new JLabel("Total de procesos: 0");

        panelTop.add(lblDisponible);
        panelTop.add(lblUsada);
        panelTop.add(lblProcesos);

        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelInput.add(new JLabel("Espacio (MB): "));

        txtEspacio = new JTextField(10);
        panelInput.add(txtEspacio);

        btnAgregar = new JButton("Agregar Proceso");
        panelInput.add(btnAgregar);

        btnGenerar = new JButton("Generar Memoria");
        panelInput.add(btnGenerar);

        panelTop.add(panelInput);

        add(panelTop, BorderLayout.NORTH);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Estado");
        modelo.addColumn("Tamaño (MB)");
        modelo.addColumn("Proceso");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // EVENTOS
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProceso();
            }
        });

        btnGenerar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                admin.generarBloques(6);
                actualizarTabla();
                actualizarLabels();
            }
        });
    }

    private void agregarProceso() {
        try {
            int espacio = Integer.parseInt(txtEspacio.getText());

            if (espacio <= 0) {
                JOptionPane.showMessageDialog(this, "Ingrese un valor mayor a 0");
                return;
            }

            boolean agregado = admin.agregarProceso(espacio);

            if (agregado) {
                JOptionPane.showMessageDialog(this, "Proceso agregado con First Fit.");
            } else {
                JOptionPane.showMessageDialog(this, "No hay espacio disponible para este proceso.");
            }

            actualizarTabla();
            actualizarLabels();
            txtEspacio.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
        }
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);

        for (BloqueMemoria b : admin.getBloques()) {
            String estado = b.isOcupado() ? "Busy" : "Free";
            modelo.addRow(new Object[]{
                    b.getId(),
                    estado,
                    b.getTamanio(),
                    b.getProceso()
            });
        }
    }

    private void actualizarLabels() {
        lblDisponible.setText("Memoria disponible: " + admin.memoriaTotalLibre() + " MB");
        lblUsada.setText("Memoria en uso: " + admin.memoriaTotalUsada() + " MB");
        lblProcesos.setText("Total de procesos: " + admin.totalProcesos());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmMemoria().setVisible(true);
        });
    }
}

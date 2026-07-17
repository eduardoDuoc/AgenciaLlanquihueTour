package gui;

import model.Reserva;
import service.GestorAgencia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaReservas extends JDialog {

    private final GestorAgencia gestor;
    private DefaultTableModel modeloTabla;

    public VentanaReservas(JFrame ventanaPadre,
                           GestorAgencia gestor) {

        super(ventanaPadre, "Reservas registradas", true);

        this.gestor = gestor;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(850, 450);
        setLocationRelativeTo(ventanaPadre);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "Reservas registradas",
                SwingConstants.CENTER
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        titulo.setBorder(
                new EmptyBorder(20, 10, 10, 10)
        );

        add(titulo, BorderLayout.NORTH);

        String[] columnas = {
                "Código",
                "Pasajero",
                "RUT",
                "Paquete",
                "Personas",
                "Idioma",
                "Guía"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tablaReservas = new JTable(modeloTabla);

        tablaReservas.setRowHeight(25);
        tablaReservas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        cargarReservas();

        JScrollPane scroll = new JScrollPane(tablaReservas);

        scroll.setBorder(
                new EmptyBorder(10, 20, 10, 20)
        );

        add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton botonActualizar = new JButton("Actualizar");
        JButton botonCerrar = new JButton("Cerrar");

        botonActualizar.addActionListener(
                e -> cargarReservas()
        );

        botonCerrar.addActionListener(
                e -> dispose()
        );

        panelBotones.add(botonActualizar);
        panelBotones.add(botonCerrar);

        panelBotones.setBorder(
                new EmptyBorder(0, 20, 15, 20)
        );

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarReservas() {

        modeloTabla.setRowCount(0);

        for (Reserva reserva : gestor.getReservas()) {

            Object[] fila = {
                    reserva.getCodigoReserva(),
                    reserva.getPasajero().getNombre(),
                    reserva.getPasajero().getRut(),
                    reserva.getPaqueteTuristico().getNombre(),
                    reserva.getCantidadPersonas(),
                    reserva.getIdioma(),
                    reserva.getGuiaAsignado().getNombre()
            };

            modeloTabla.addRow(fila);
        }
    }
}
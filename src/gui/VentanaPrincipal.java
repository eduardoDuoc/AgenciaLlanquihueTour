package gui;

import model.PaqueteTuristico;
import service.GestorAgencia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final GestorAgencia gestor;
    private JPanel panelPaquetes;

    public VentanaPrincipal(GestorAgencia gestor) {

        this.gestor = gestor;

        setTitle("Agencia Llanquihue Tour");
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "Paquetes turísticos disponibles",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBorder(new EmptyBorder(20, 10, 10, 10));

        add(titulo, BorderLayout.NORTH);

        panelPaquetes = new JPanel();
        panelPaquetes.setLayout(
                new BoxLayout(panelPaquetes, BoxLayout.Y_AXIS)
        );

        panelPaquetes.setBorder(
                new EmptyBorder(10, 20, 20, 20)
        );

        cargarPaquetes();

        JScrollPane scroll = new JScrollPane(panelPaquetes);
        scroll.setBorder(null);

        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

// BOTÓN MODIFICAR PASAJERO
        JButton botonModificarPasajero =
                new JButton("Modificar pasajero");

        botonModificarPasajero.addActionListener(e -> {

            VentanaModificarPasajero ventana =
                    new VentanaModificarPasajero(
                            this,
                            gestor
                    );

            ventana.setVisible(true);
        });

// BOTÓN VER RESERVAS
        JButton botonVerReservas =
                new JButton("Ver reservas");

        botonVerReservas.addActionListener(e -> {

            VentanaReservas ventanaReservas =
                    new VentanaReservas(
                            this,
                            gestor
                    );

            ventanaReservas.setVisible(true);
        });

        JButton botonModificarPaquete =
                new JButton("Modificar paquete");

        botonModificarPaquete.addActionListener(e -> {

            VentanaModificarPaquete ventana =
                    new VentanaModificarPaquete(
                            this,
                            gestor,
                            this::cargarPaquetes
                    );

            ventana.setVisible(true);
        });

        JButton botonModificarReserva =
                new JButton("Modificar reserva");

        botonModificarReserva.addActionListener(e -> {

            VentanaModificarReserva ventana =
                    new VentanaModificarReserva(
                            this,
                            gestor,
                            this::cargarPaquetes
                    );

            ventana.setVisible(true);
        });

// ORDEN DE LOS BOTONES
        panelInferior.add(botonModificarPasajero);
        panelInferior.add(botonModificarPaquete);
        panelInferior.add(botonModificarReserva);
        panelInferior.add(botonVerReservas);

        panelInferior.setBorder(
                new EmptyBorder(5, 20, 15, 20)
        );

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargarPaquetes() {

        panelPaquetes.removeAll();

        for (PaqueteTuristico paquete : gestor.getPaquetes()) {

            JPanel tarjeta = crearTarjetaPaquete(paquete);

            panelPaquetes.add(tarjeta);
            panelPaquetes.add(Box.createVerticalStrut(12));
        }

        panelPaquetes.revalidate();
        panelPaquetes.repaint();
    }

    private JPanel crearTarjetaPaquete(
            PaqueteTuristico paquete) {

        JPanel tarjeta = new JPanel(new BorderLayout(15, 10));

        tarjeta.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEtchedBorder(),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        JPanel datos = new JPanel();
        datos.setLayout(new BoxLayout(datos, BoxLayout.Y_AXIS));

        JLabel nombre = new JLabel(paquete.getNombre());

        nombre.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        JLabel codigo = new JLabel(
                "Código: " + paquete.getCodigo()
        );

        JLabel precio = new JLabel(
                "Precio: $" + String.format(
                        "%,.0f",
                        paquete.getPrecio()
                )
        );

        JLabel cupos = new JLabel(
                "Cupos disponibles: "
                        + paquete.getCuposDisponibles()
        );

        JLabel estado = new JLabel(
                "Estado: " + paquete.obtenerEstado()
        );

        datos.add(nombre);
        datos.add(Box.createVerticalStrut(5));
        datos.add(codigo);
        datos.add(precio);
        datos.add(cupos);
        datos.add(estado);

        JPanel botones = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        JButton botonDetalles = new JButton("Ver detalles");
        JButton botonReservar = new JButton("Reservar");

        botonDetalles.addActionListener(e ->
                mostrarDetalles(paquete)
        );

        botonReservar.addActionListener(e -> {

            VentanaReserva ventanaReserva =
                    new VentanaReserva(
                            this,
                            gestor,
                            paquete,
                            this::cargarPaquetes
                    );

            ventanaReserva.setVisible(true);
        });

        if (paquete.obtenerEstado().equals("AGOTADO")) {
            botonReservar.setEnabled(false);
        }

        botones.add(botonDetalles);
        botones.add(botonReservar);

        tarjeta.add(datos, BorderLayout.CENTER);
        tarjeta.add(botones, BorderLayout.EAST);

        return tarjeta;
    }

    private void mostrarDetalles(PaqueteTuristico paquete) {

        String detalles =
                "Código: " + paquete.getCodigo()
                        + "\nNombre: " + paquete.getNombre()
                        + "\nDescripción: "
                        + paquete.getDescripcion()
                        + "\nPrecio: $"
                        + String.format(
                        "%,.0f",
                        paquete.getPrecio()
                )
                        + "\nCupos disponibles: "
                        + paquete.getCuposDisponibles()
                        + "\nEstado: "
                        + paquete.obtenerEstado()
                        + "\n\nITINERARIO\n"
                        + paquete.getItinerario();

        JOptionPane.showMessageDialog(
                this,
                detalles,
                "Detalles del paquete",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
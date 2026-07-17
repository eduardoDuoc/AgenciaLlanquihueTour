package gui;

import exceptions.CupoNoDisponibleException;
import exceptions.DatoInvalidoException;
import exceptions.GuiaNoDisponibleException;
import exceptions.RegistroNoEncontradoException;
import model.GuiaLocal;
import model.PaqueteTuristico;
import model.Reserva;
import service.GestorAgencia;
import data.EscritorArchivos;
import java.io.IOException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaModificarReserva extends JDialog {

    private final GestorAgencia gestor;
    private final Runnable actualizarVentanaPrincipal;

    private JComboBox<String> comboReservas;
    private JComboBox<String> comboPaquetes;
    private JComboBox<String> comboIdioma;

    private JTextField campoPasajero;
    private JTextField campoCantidad;
    private JTextField campoGuia;

    private JButton botonGuardar;

    public VentanaModificarReserva(
            JFrame ventanaPadre,
            GestorAgencia gestor,
            Runnable actualizarVentanaPrincipal) {

        super(ventanaPadre, "Modificar reserva", true);

        this.gestor = gestor;
        this.actualizarVentanaPrincipal =
                actualizarVentanaPrincipal;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();

        pack();
        setMinimumSize(new Dimension(620, 450));
        setLocationRelativeTo(ventanaPadre);
    }

    private void iniciarComponentes() {

        JPanel panelPrincipal = new JPanel(
                new BorderLayout(10, 10)
        );

        panelPrincipal.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JLabel titulo = new JLabel(
                "Modificar reserva",
                SwingConstants.CENTER
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 21)
        );

        panelPrincipal.add(
                titulo,
                BorderLayout.NORTH
        );

        JPanel formulario = new JPanel(
                new GridBagLayout()
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        comboReservas = new JComboBox<>();
        comboPaquetes = new JComboBox<>();

        comboIdioma = new JComboBox<>(
                new String[]{
                        "Español",
                        "Inglés",
                        "Chino"
                }
        );

        campoPasajero = new JTextField(22);
        campoCantidad = new JTextField(22);
        campoGuia = new JTextField(22);

        campoPasajero.setEditable(false);
        campoGuia.setEditable(false);

        cargarOpcionesReservas();
        cargarOpcionesPaquetes();

        agregarFila(
                formulario,
                gbc,
                0,
                "Reserva:",
                comboReservas
        );

        agregarFila(
                formulario,
                gbc,
                1,
                "Pasajero:",
                campoPasajero
        );

        agregarFila(
                formulario,
                gbc,
                2,
                "Paquete:",
                comboPaquetes
        );

        agregarFila(
                formulario,
                gbc,
                3,
                "Cantidad de personas:",
                campoCantidad
        );

        agregarFila(
                formulario,
                gbc,
                4,
                "Idioma:",
                comboIdioma
        );

        agregarFila(
                formulario,
                gbc,
                5,
                "Guía compatible:",
                campoGuia
        );

        panelPrincipal.add(
                formulario,
                BorderLayout.CENTER
        );

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        botonGuardar =
                new JButton("Guardar cambios");

        JButton botonCancelar =
                new JButton("Cancelar");

        botonGuardar.addActionListener(
                e -> guardarCambios()
        );

        botonCancelar.addActionListener(
                e -> dispose()
        );

        comboReservas.addActionListener(
                e -> cargarDatosReservaSeleccionada()
        );

        comboIdioma.addActionListener(
                e -> actualizarGuiaCompatible()
        );

        panelBotones.add(botonGuardar);
        panelBotones.add(botonCancelar);

        panelPrincipal.add(
                panelBotones,
                BorderLayout.SOUTH
        );

        getRootPane().setDefaultButton(
                botonGuardar
        );

        setContentPane(panelPrincipal);

        cargarDatosReservaSeleccionada();
    }

    private void cargarOpcionesReservas() {

        comboReservas.removeAllItems();

        for (Reserva reserva : gestor.getReservas()) {

            comboReservas.addItem(
                    reserva.getCodigoReserva()
                            + " - "
                            + reserva.getPasajero().getNombre()
                            + " - "
                            + reserva.getPaqueteTuristico().getNombre()
            );
        }
    }

    private void cargarOpcionesPaquetes() {

        comboPaquetes.removeAllItems();

        for (PaqueteTuristico paquete :
                gestor.getPaquetes()) {

            comboPaquetes.addItem(
                    paquete.getCodigo()
                            + " - "
                            + paquete.getNombre()
            );
        }
    }

    private Reserva obtenerReservaSeleccionada() {

        String seleccion =
                (String) comboReservas.getSelectedItem();

        if (seleccion == null) {
            return null;
        }

        String codigo =
                seleccion.split(" - ", 2)[0];

        return gestor.buscarReservaPorCodigo(codigo);
    }

    private String obtenerCodigoPaqueteSeleccionado() {

        String seleccion =
                (String) comboPaquetes.getSelectedItem();

        if (seleccion == null) {
            return null;
        }

        return seleccion.split(" - ", 2)[0];
    }

    private void cargarDatosReservaSeleccionada() {

        Reserva reserva =
                obtenerReservaSeleccionada();

        if (reserva == null) {

            botonGuardar.setEnabled(false);
            limpiarCampos();

            return;
        }

        botonGuardar.setEnabled(true);

        campoPasajero.setText(
                reserva.getPasajero().getNombre()
                        + " - "
                        + reserva.getPasajero().getRut()
        );

        campoCantidad.setText(
                String.valueOf(
                        reserva.getCantidadPersonas()
                )
        );

        comboIdioma.setSelectedItem(
                reserva.getIdioma()
        );

        seleccionarPaquete(
                reserva.getPaqueteTuristico().getCodigo()
        );

        actualizarGuiaCompatible();
    }

    private void seleccionarPaquete(String codigo) {

        for (int i = 0;
             i < comboPaquetes.getItemCount();
             i++) {

            String opcion =
                    comboPaquetes.getItemAt(i);

            if (opcion.startsWith(codigo + " - ")) {

                comboPaquetes.setSelectedIndex(i);
                break;
            }
        }
    }

    private void actualizarGuiaCompatible() {

        Object seleccion =
                comboIdioma.getSelectedItem();

        if (seleccion == null) {

            campoGuia.setText("");
            return;
        }

        String idioma =
                seleccion.toString();

        GuiaLocal guia =
                gestor.buscarGuiaPorIdioma(idioma);

        if (guia == null) {

            campoGuia.setText(
                    "Sin guía disponible"
            );

        } else {

            campoGuia.setText(
                    guia.getNombre()
            );
        }
    }

    private void guardarCambios() {

        Reserva reserva =
                obtenerReservaSeleccionada();

        if (reserva == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar una reserva.",
                    "Reserva no seleccionada",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            String codigoPaquete =
                    obtenerCodigoPaqueteSeleccionado();

            if (codigoPaquete == null) {

                throw new DatoInvalidoException(
                        "Debe seleccionar un paquete."
                );
            }

            int cantidadPersonas =
                    Integer.parseInt(
                            campoCantidad.getText().trim()
                    );

            String idioma =
                    comboIdioma
                            .getSelectedItem()
                            .toString();

            Object[] opciones = {
                    "Guardar cambios",
                    "Cancelar"
            };

            int confirmacion =
                    JOptionPane.showOptionDialog(
                            this,
                            "¿Desea modificar la reserva?\n\n"
                                    + "Código: "
                                    + reserva.getCodigoReserva()
                                    + "\nPasajero: "
                                    + reserva.getPasajero().getNombre()
                                    + "\nCantidad: "
                                    + cantidadPersonas
                                    + "\nIdioma: "
                                    + idioma,
                            "Confirmar modificación",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            opciones,
                            opciones[0]
                    );

            if (confirmacion != 0) {
                return;
            }

            gestor.modificarReserva(
                    reserva.getCodigoReserva(),
                    codigoPaquete,
                    cantidadPersonas,
                    idioma
            );

            EscritorArchivos.guardarReservas(
                    "src/data/reservas.txt",
                    gestor.getReservas()
            );

            if (cantidadPersonas <= 0) {
                throw new DatoInvalidoException(
                        "La cantidad de personas debe ser mayor que cero."
                );
            }

            Reserva reservaActualizada =
                    gestor.buscarReservaPorCodigo(
                            reserva.getCodigoReserva()
                    );

            JOptionPane.showMessageDialog(
                    this,
                    "La reserva fue modificada correctamente.\n\n"
                            + "Paquete: "
                            + reservaActualizada
                            .getPaqueteTuristico()
                            .getNombre()
                            + "\nCantidad: "
                            + reservaActualizada
                            .getCantidadPersonas()
                            + "\nIdioma: "
                            + reservaActualizada.getIdioma()
                            + "\nGuía: "
                            + reservaActualizada
                            .getGuiaAsignado()
                            .getNombre(),
                    "Modificación realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            actualizarVentanaPrincipal.run();

            dispose();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "La cantidad de personas debe ser un número entero.",
                    "Dato inválido",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "La reserva se modificó, pero no se pudo guardar "
                            + "en el archivo:\n"
                            + e.getMessage(),
                    "Error de guardado",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (RegistroNoEncontradoException |
                 DatoInvalidoException |
                 CupoNoDisponibleException |
                 GuiaNoDisponibleException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "No se pudo modificar la reserva",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void agregarFila(
            JPanel panel,
            GridBagConstraints gbc,
            int fila,
            String texto,
            JComponent componente) {

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;

        panel.add(
                new JLabel(texto),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(
                componente,
                gbc
        );
    }

    private void limpiarCampos() {

        campoPasajero.setText("");
        campoCantidad.setText("");
        campoGuia.setText("");
    }
}
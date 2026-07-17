package gui;

import exceptions.*;
import model.Direccion;
import model.PaqueteTuristico;
import model.Pasajero;
import model.Reserva;
import service.GestorAgencia;
import data.EscritorArchivos;

import java.io.IOException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaReserva extends JDialog {

    private final GestorAgencia gestor;
    private final PaqueteTuristico paquete;
    private final Runnable actualizarVentanaPrincipal;

    private JTextField campoRut;
    private JTextField campoNombre;
    private JTextField campoEmail;
    private JTextField campoTelefono;
    private JTextField campoPais;
    private JTextField campoCiudad;
    private JTextField campoCalle;
    private JTextField campoCantidad;

    private JComboBox<String> comboIdioma;

    public VentanaReserva(JFrame ventanaPadre,
                          GestorAgencia gestor,
                          PaqueteTuristico paquete,
                          Runnable actualizarVentanaPrincipal) {

        super(ventanaPadre, "Realizar reserva", true);

        this.gestor = gestor;
        this.paquete = paquete;
        this.actualizarVentanaPrincipal =
                actualizarVentanaPrincipal;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();

        pack();
        setMinimumSize(new Dimension(520, 620));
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
                "Reserva: " + paquete.getNombre(),
                SwingConstants.CENTER
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        JLabel informacionPaquete = new JLabel(
                "<html>" +
                        "Código: " + paquete.getCodigo() + "<br>" +
                        "Precio por persona: $" +
                        String.format("%,.0f", paquete.getPrecio()) +
                        "<br>" +
                        "Cupos disponibles: " +
                        paquete.getCuposDisponibles() +
                        "</html>"
        );

        JPanel encabezado = new JPanel();
        encabezado.setLayout(
                new BoxLayout(encabezado, BoxLayout.Y_AXIS)
        );

        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        informacionPaquete.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(10));
        encabezado.add(informacionPaquete);

        panelPrincipal.add(
                encabezado,
                BorderLayout.NORTH
        );

        JPanel formulario = new JPanel(
                new GridBagLayout()
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        campoRut = new JTextField(18);
        campoNombre = new JTextField(18);
        campoEmail = new JTextField(18);
        campoTelefono = new JTextField(18);
        campoPais = new JTextField(18);
        campoCiudad = new JTextField(18);
        campoCalle = new JTextField(18);
        campoCantidad = new JTextField(18);

        comboIdioma = new JComboBox<>(
                new String[]{
                        "Español",
                        "Inglés",
                        "Chino"
                }
        );

        JButton botonBuscar =
                new JButton("Buscar pasajero");

        agregarFila(
                formulario,
                gbc,
                0,
                "RUT:",
                campoRut
        );

        gbc.gridx = 2;
        gbc.gridy = 0;

        formulario.add(botonBuscar, gbc);

        agregarFila(
                formulario,
                gbc,
                1,
                "Nombre:",
                campoNombre
        );

        agregarFila(
                formulario,
                gbc,
                2,
                "Correo:",
                campoEmail
        );

        agregarFila(
                formulario,
                gbc,
                3,
                "Teléfono:",
                campoTelefono
        );

        agregarFila(
                formulario,
                gbc,
                4,
                "País:",
                campoPais
        );

        agregarFila(
                formulario,
                gbc,
                5,
                "Ciudad:",
                campoCiudad
        );

        agregarFila(
                formulario,
                gbc,
                6,
                "Calle:",
                campoCalle
        );

        agregarFila(
                formulario,
                gbc,
                7,
                "Cantidad de personas:",
                campoCantidad
        );

        agregarFila(
                formulario,
                gbc,
                8,
                "Idioma del tour:",
                comboIdioma
        );

        botonBuscar.addActionListener(
                e -> buscarPasajero()
        );

        panelPrincipal.add(
                formulario,
                BorderLayout.CENTER
        );

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton botonCancelar =
                new JButton("Cancelar");

        JButton botonConfirmar =
                new JButton("Confirmar reserva");

        botonCancelar.addActionListener(
                e -> dispose()
        );

        botonConfirmar.addActionListener(
                e -> confirmarReserva()
        );

        panelBotones.add(botonCancelar);
        panelBotones.add(botonConfirmar);

        panelPrincipal.add(
                panelBotones,
                BorderLayout.SOUTH
        );

        setContentPane(panelPrincipal);
    }

    private void agregarFila(JPanel panel,
                             GridBagConstraints gbc,
                             int fila,
                             String texto,
                             JComponent componente) {

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;

        panel.add(new JLabel(texto), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(componente, gbc);
    }

    private void buscarPasajero() {

        String rut = campoRut.getText().trim();

        if (rut.isBlank()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un RUT para buscar.",
                    "Dato obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Pasajero pasajero =
                gestor.buscarPasajeroPorRut(rut);

        if (pasajero == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "El pasajero no está registrado.\n" +
                            "Complete sus datos para registrarlo.",
                    "Pasajero nuevo",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarDatosPasajero();
            return;
        }

        campoNombre.setText(
                pasajero.getNombre()
        );

        campoEmail.setText(
                pasajero.getEmail()
        );

        campoTelefono.setText(
                pasajero.getTelefono()
        );

        campoPais.setText(
                pasajero.getDireccion().getPais()
        );

        campoCiudad.setText(
                pasajero.getDireccion().getCiudad()
        );

        campoCalle.setText(
                pasajero.getDireccion().getCalle()
        );

        JOptionPane.showMessageDialog(
                this,
                "Pasajero encontrado.",
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void confirmarReserva() {

        try {

            String rut =
                    campoRut.getText().trim();

            if (rut.isBlank()) {
                throw new DatoInvalidoException(
                        "Debe ingresar el RUT del pasajero."
                );
            }

            Pasajero pasajero =
                    gestor.buscarPasajeroPorRut(rut);

            boolean pasajeroNuevo =
                    pasajero == null;

            if (pasajeroNuevo) {
                pasajero = crearPasajero();
            }

            int cantidadPersonas =
                    Integer.parseInt(
                            campoCantidad.getText().trim()
                    );

            if (cantidadPersonas <= 0) {
                throw new DatoInvalidoException(
                        "La cantidad de personas debe ser mayor que cero."
                );
            }

            String idioma =
                    comboIdioma.getSelectedItem().toString();

            Object[] opciones = {
                    "Confirmar reserva",
                    "Cancelar"
            };

            int confirmacion =
                    JOptionPane.showOptionDialog(
                            this,
                            "¿Confirma la reserva para "
                                    + cantidadPersonas
                                    + " persona(s)?\n\n"
                                    + "Pasajero: "
                                    + pasajero.getNombre()
                                    + "\nPaquete: "
                                    + paquete.getNombre()
                                    + "\nIdioma: "
                                    + idioma,
                            "Confirmar reserva",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            opciones,
                            opciones[0]
                    );

            if (confirmacion != 0) {
                return;
            }

            if (pasajeroNuevo) {
                gestor.agregarPasajero(pasajero);
            }

            String codigoReserva =
                    gestor.generarCodigoReserva();

            Reserva reserva =
                    gestor.realizarReserva(
                            codigoReserva,
                            pasajero,
                            paquete.getCodigo(),
                            idioma,
                            cantidadPersonas
                    );

            EscritorArchivos.guardarPasajeros(
                    "src/data/pasajeros.txt",
                    gestor.getPasajeros()
            );

            EscritorArchivos.guardarReservas(
                    "src/data/reservas.txt",
                    gestor.getReservas()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reserva realizada y guardada correctamente.\n\n"
                            + "Código: "
                            + reserva.getCodigoReserva()
                            + "\nPaquete: "
                            + reserva.getPaqueteTuristico().getNombre()
                            + "\nGuía asignado: "
                            + reserva.getGuiaAsignado().getNombre()
                            + "\nIdioma: "
                            + reserva.getIdioma()
                            + "\nCantidad: "
                            + reserva.getCantidadPersonas(),
                    "Reserva confirmada",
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
                    "La reserva se realizó, pero ocurrió un error "
                            + "al guardarla en los archivos:\n"
                            + e.getMessage(),
                    "Error de guardado",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (DatoInvalidoException |
                 RegistroDuplicadoException |
                 RegistroNoEncontradoException |
                 CupoNoDisponibleException |
                 GuiaNoDisponibleException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "No se pudo realizar la reserva",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private Pasajero crearPasajero()
            throws DatoInvalidoException {

        String rut =
                campoRut.getText().trim();

        String nombre =
                campoNombre.getText().trim();

        String email =
                campoEmail.getText().trim();

        String telefono =
                campoTelefono.getText().trim();

        String pais =
                campoPais.getText().trim();

        String ciudad =
                campoCiudad.getText().trim();

        String calle =
                campoCalle.getText().trim();

        if (rut.isBlank() ||
                nombre.isBlank() ||
                email.isBlank() ||
                telefono.isBlank() ||
                pais.isBlank() ||
                ciudad.isBlank() ||
                calle.isBlank()) {

            throw new DatoInvalidoException(
                    "Complete todos los datos del pasajero."
            );
        }

        if (!email.contains("@")) {
            throw new DatoInvalidoException(
                    "El correo electrónico no es válido."
            );
        }

        Direccion direccion = new Direccion(
                pais,
                ciudad,
                calle
        );

        return new Pasajero(
                nombre,
                direccion,
                email,
                telefono,
                rut
        );
    }

    private void limpiarDatosPasajero() {

        campoNombre.setText("");
        campoEmail.setText("");
        campoTelefono.setText("");
        campoPais.setText("");
        campoCiudad.setText("");
        campoCalle.setText("");
    }
}
package gui;

import data.EscritorArchivos;
import exceptions.DatoInvalidoException;
import exceptions.RegistroNoEncontradoException;
import model.Direccion;
import model.Pasajero;
import service.GestorAgencia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

public class VentanaModificarPasajero extends JDialog {

    private final GestorAgencia gestor;

    private JTextField campoRut;
    private JTextField campoNombre;
    private JTextField campoEmail;
    private JTextField campoTelefono;
    private JTextField campoPais;
    private JTextField campoCiudad;
    private JTextField campoCalle;

    private JButton botonGuardar;

    public VentanaModificarPasajero(
            JFrame ventanaPadre,
            GestorAgencia gestor) {

        super(ventanaPadre, "Modificar pasajero", true);

        this.gestor = gestor;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();

        pack();
        setMinimumSize(new Dimension(520, 470));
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
                "Modificar datos del pasajero",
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

        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        campoRut = new JTextField(18);
        campoNombre = new JTextField(18);
        campoEmail = new JTextField(18);
        campoTelefono = new JTextField(18);
        campoPais = new JTextField(18);
        campoCiudad = new JTextField(18);
        campoCalle = new JTextField(18);

        JButton botonBuscar =
                new JButton("Buscar");

        agregarFila(
                formulario,
                gbc,
                0,
                "RUT:",
                campoRut
        );

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0;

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

        botonGuardar =
                new JButton("Guardar cambios");

        JButton botonCancelar =
                new JButton("Cancelar");

        bloquearCampos();

        botonGuardar.addActionListener(
                e -> guardarCambios()
        );

        botonCancelar.addActionListener(
                e -> dispose()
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

    private void buscarPasajero() {

        String rut =
                campoRut.getText().trim();

        if (rut.isBlank()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el RUT del pasajero.",
                    "Dato obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Pasajero pasajero =
                gestor.buscarPasajeroPorRut(rut);

        if (pasajero == null) {

            limpiarCampos();
            bloquearCampos();

            JOptionPane.showMessageDialog(
                    this,
                    "No se encontró un pasajero con el RUT "
                            + rut,
                    "Pasajero no encontrado",
                    JOptionPane.ERROR_MESSAGE
            );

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

        habilitarCampos();

        JOptionPane.showMessageDialog(
                this,
                "Pasajero encontrado.\n"
                        + "Puede modificar sus datos.",
                "Resultado de búsqueda",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void guardarCambios() {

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

        if (nombre.isBlank()
                || email.isBlank()
                || telefono.isBlank()
                || pais.isBlank()
                || ciudad.isBlank()
                || calle.isBlank()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Complete todos los datos del pasajero.",
                    "Datos incompletos",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        Object[] opciones = {
                "Guardar cambios",
                "Cancelar"
        };

        int confirmacion =
                JOptionPane.showOptionDialog(
                        this,
                        "¿Desea guardar los cambios del pasajero?\n\n"
                                + "RUT: " + rut
                                + "\nNombre: " + nombre,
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

        try {

            Direccion nuevaDireccion =
                    new Direccion(
                            pais,
                            ciudad,
                            calle
                    );

            gestor.modificarPasajero(
                    rut,
                    nombre,
                    telefono,
                    email,
                    nuevaDireccion
            );

            EscritorArchivos.guardarPasajeros(
                    "src/data/pasajeros.txt",
                    gestor.getPasajeros()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Los datos del pasajero fueron modificados "
                            + "y guardados correctamente.",
                    "Modificación realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El pasajero se modificó, pero no se pudo "
                            + "guardar el archivo:\n"
                            + e.getMessage(),
                    "Error de guardado",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (RegistroNoEncontradoException |
                 DatoInvalidoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "No se pudieron guardar los cambios",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void bloquearCampos() {

        campoNombre.setEnabled(false);
        campoEmail.setEnabled(false);
        campoTelefono.setEnabled(false);
        campoPais.setEnabled(false);
        campoCiudad.setEnabled(false);
        campoCalle.setEnabled(false);

        botonGuardar.setEnabled(false);
    }

    private void habilitarCampos() {

        campoNombre.setEnabled(true);
        campoEmail.setEnabled(true);
        campoTelefono.setEnabled(true);
        campoPais.setEnabled(true);
        campoCiudad.setEnabled(true);
        campoCalle.setEnabled(true);

        botonGuardar.setEnabled(true);
    }

    private void limpiarCampos() {

        campoNombre.setText("");
        campoEmail.setText("");
        campoTelefono.setText("");
        campoPais.setText("");
        campoCiudad.setText("");
        campoCalle.setText("");
    }
}
package gui;

import data.EscritorArchivos;
import exceptions.DatoInvalidoException;
import exceptions.RegistroNoEncontradoException;
import model.Itinerario;
import model.PaqueteTuristico;
import service.GestorAgencia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

public class VentanaModificarPaquete extends JDialog {

    private final GestorAgencia gestor;
    private final Runnable actualizarVentanaPrincipal;

    private JComboBox<String> comboPaquetes;

    private JTextField campoNombre;
    private JTextField campoDescripcion;
    private JTextField campoPrecio;
    private JTextField campoCupoMaximo;
    private JTextField campoLugarSalida;
    private JTextField campoHoraSalida;
    private JTextField campoLugarLlegada;
    private JTextField campoHoraLlegada;

    private JButton botonGuardar;

    public VentanaModificarPaquete(
            JFrame ventanaPadre,
            GestorAgencia gestor,
            Runnable actualizarVentanaPrincipal) {

        super(ventanaPadre, "Modificar paquete", true);

        this.gestor = gestor;
        this.actualizarVentanaPrincipal =
                actualizarVentanaPrincipal;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();

        pack();
        setMinimumSize(new Dimension(600, 600));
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
                "Modificar paquete turístico",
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

        comboPaquetes = new JComboBox<>();

        campoNombre = new JTextField(22);
        campoDescripcion = new JTextField(22);
        campoPrecio = new JTextField(22);
        campoCupoMaximo = new JTextField(22);
        campoLugarSalida = new JTextField(22);
        campoHoraSalida = new JTextField(22);
        campoLugarLlegada = new JTextField(22);
        campoHoraLlegada = new JTextField(22);

        cargarOpcionesPaquetes();

        agregarFila(
                formulario,
                gbc,
                0,
                "Paquete:",
                comboPaquetes
        );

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
                "Descripción:",
                campoDescripcion
        );

        agregarFila(
                formulario,
                gbc,
                3,
                "Precio:",
                campoPrecio
        );

        agregarFila(
                formulario,
                gbc,
                4,
                "Cupo máximo:",
                campoCupoMaximo
        );

        agregarFila(
                formulario,
                gbc,
                5,
                "Lugar de salida:",
                campoLugarSalida
        );

        agregarFila(
                formulario,
                gbc,
                6,
                "Hora de salida:",
                campoHoraSalida
        );

        agregarFila(
                formulario,
                gbc,
                7,
                "Lugar de llegada:",
                campoLugarLlegada
        );

        agregarFila(
                formulario,
                gbc,
                8,
                "Hora de llegada:",
                campoHoraLlegada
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

        comboPaquetes.addActionListener(
                e -> cargarDatosPaqueteSeleccionado()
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

        cargarDatosPaqueteSeleccionado();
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

    private void cargarDatosPaqueteSeleccionado() {

        PaqueteTuristico paquete =
                obtenerPaqueteSeleccionado();

        if (paquete == null) {

            botonGuardar.setEnabled(false);
            limpiarCampos();

            return;
        }

        botonGuardar.setEnabled(true);

        campoNombre.setText(
                paquete.getNombre()
        );

        campoDescripcion.setText(
                paquete.getDescripcion()
        );

        campoPrecio.setText(
                String.valueOf(
                        paquete.getPrecio()
                )
        );

        campoCupoMaximo.setText(
                String.valueOf(
                        paquete.getCupoMaximo()
                )
        );

        Itinerario itinerario =
                paquete.getItinerario();

        campoLugarSalida.setText(
                itinerario.getLugarSalida()
        );

        campoHoraSalida.setText(
                itinerario.getHoraSalida()
        );

        campoLugarLlegada.setText(
                itinerario.getLugarLlegada()
        );

        campoHoraLlegada.setText(
                itinerario.getHoraLlegada()
        );
    }

    private PaqueteTuristico obtenerPaqueteSeleccionado() {

        String seleccion =
                (String) comboPaquetes.getSelectedItem();

        if (seleccion == null) {
            return null;
        }

        String codigo =
                seleccion.split(" - ", 2)[0];

        return gestor.buscarPaquetePorCodigo(codigo);
    }

    private void guardarCambios() {

        PaqueteTuristico paquete =
                obtenerPaqueteSeleccionado();

        if (paquete == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un paquete.",
                    "Paquete no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            String nombre =
                    campoNombre.getText().trim();

            String descripcion =
                    campoDescripcion.getText().trim();

            double precio =
                    Double.parseDouble(
                            campoPrecio.getText().trim()
                    );

            int cupoMaximo =
                    Integer.parseInt(
                            campoCupoMaximo
                                    .getText()
                                    .trim()
                    );

            String lugarSalida =
                    campoLugarSalida
                            .getText()
                            .trim();

            String horaSalida =
                    campoHoraSalida
                            .getText()
                            .trim();

            String lugarLlegada =
                    campoLugarLlegada
                            .getText()
                            .trim();

            String horaLlegada =
                    campoHoraLlegada
                            .getText()
                            .trim();

            if (nombre.isBlank()
                    || descripcion.isBlank()
                    || lugarSalida.isBlank()
                    || horaSalida.isBlank()
                    || lugarLlegada.isBlank()
                    || horaLlegada.isBlank()) {

                throw new DatoInvalidoException(
                        "Complete todos los datos del paquete."
                );
            }

            if (precio <= 0) {

                throw new DatoInvalidoException(
                        "El precio debe ser mayor que cero."
                );
            }

            if (cupoMaximo <= 0) {

                throw new DatoInvalidoException(
                        "El cupo máximo debe ser mayor que cero."
                );
            }

            Object[] opciones = {
                    "Guardar cambios",
                    "Cancelar"
            };

            int confirmacion =
                    JOptionPane.showOptionDialog(
                            this,
                            "¿Desea guardar los cambios?\n\n"
                                    + "Código: "
                                    + paquete.getCodigo()
                                    + "\nPaquete: "
                                    + nombre,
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

            Itinerario nuevoItinerario =
                    new Itinerario(
                            lugarSalida,
                            horaSalida,
                            lugarLlegada,
                            horaLlegada
                    );

            gestor.modificarPaquete(
                    paquete.getCodigo(),
                    nombre,
                    descripcion,
                    precio,
                    cupoMaximo,
                    horaSalida,
                    nuevoItinerario
            );

            EscritorArchivos.guardarPaquetes(
                    "src/data/paquetes.txt",
                    gestor.getPaquetes()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "El paquete fue modificado "
                            + "y guardado correctamente.",
                    "Modificación realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            actualizarVentanaPrincipal.run();

            dispose();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El precio y el cupo máximo deben ser números válidos.",
                    "Dato inválido",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El paquete se modificó, pero no se pudo "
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

        campoNombre.setText("");
        campoDescripcion.setText("");
        campoPrecio.setText("");
        campoCupoMaximo.setText("");
        campoLugarSalida.setText("");
        campoHoraSalida.setText("");
        campoLugarLlegada.setText("");
        campoHoraLlegada.setText("");
    }
}
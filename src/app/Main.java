package app;

import data.LectorArchivos;
import exceptions.CupoNoDisponibleException;
import exceptions.DatoInvalidoException;
import exceptions.GuiaNoDisponibleException;
import exceptions.RegistroDuplicadoException;
import exceptions.RegistroNoEncontradoException;
import gui.VentanaPrincipal;
import service.GestorAgencia;

import javax.swing.*;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        GestorAgencia gestor = new GestorAgencia();

        try {

            // Primero se cargan los guías disponibles.
            LectorArchivos.cargarGuias(
                    "src/data/guias.txt",
                    gestor
            );

            // Luego se cargan los paquetes turísticos.
            LectorArchivos.cargarPaquetes(
                    "src/data/paquetes.txt",
                    gestor
            );

            // Después se cargan los pasajeros registrados.
            LectorArchivos.cargarPasajeros(
                    "src/data/pasajeros.txt",
                    gestor
            );

            // Finalmente se cargan las reservas.
            LectorArchivos.cargarReservas(
                    "src/data/reservas.txt",
                    gestor
            );

            // Inicia la interfaz gráfica.
            SwingUtilities.invokeLater(() -> {

                VentanaPrincipal ventana =
                        new VentanaPrincipal(gestor);

                ventana.setVisible(true);
            });

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo leer uno de los archivos:\n"
                            + e.getMessage(),
                    "Error de archivo",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (DatoInvalidoException |
                 RegistroDuplicadoException |
                 RegistroNoEncontradoException |
                 CupoNoDisponibleException |
                 GuiaNoDisponibleException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al cargar los datos:\n"
                            + e.getMessage(),
                    "Error de carga",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
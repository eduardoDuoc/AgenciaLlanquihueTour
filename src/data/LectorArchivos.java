package data;

import exceptions.DatoInvalidoException;
import exceptions.RegistroDuplicadoException;
import exceptions.RegistroNoEncontradoException;
import model.*;
import service.GestorAgencia;
import exceptions.CupoNoDisponibleException;
import exceptions.GuiaNoDisponibleException;
import exceptions.RegistroNoEncontradoException;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class LectorArchivos {

    public static void cargarPaquetes(String rutaArchivo,
                                      GestorAgencia gestor)
            throws IOException,
            DatoInvalidoException,
            RegistroDuplicadoException {

        try (BufferedReader lector = Files.newBufferedReader(
                Path.of(rutaArchivo),
                StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                if (linea.isBlank() || linea.startsWith("#")) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length != 9) {
                    throw new DatoInvalidoException(
                            "Formato incorrecto en paquetes.txt, línea "
                                    + numeroLinea
                    );
                }

                try {
                    String codigo = datos[0].trim();
                    String nombre = datos[1].trim();
                    String descripcion = datos[2].trim();
                    double precio = Double.parseDouble(datos[3].trim());
                    int cupoMaximo = Integer.parseInt(datos[4].trim());

                    String lugarSalida = datos[5].trim();
                    String horaSalida = datos[6].trim();
                    String lugarLlegada = datos[7].trim();
                    String horaLlegada = datos[8].trim();

                    Itinerario itinerario = new Itinerario(
                            lugarSalida,
                            horaSalida,
                            lugarLlegada,
                            horaLlegada
                    );

                    PaqueteTuristico paquete = new PaqueteTuristico(
                            codigo,
                            nombre,
                            descripcion,
                            precio,
                            cupoMaximo,
                            horaSalida,
                            itinerario
                    );

                    gestor.agregarPaquete(paquete);

                } catch (NumberFormatException e) {
                    throw new DatoInvalidoException(
                            "Precio o cupo inválido en paquetes.txt, línea "
                                    + numeroLinea
                    );
                }
            }
        }
    }

    public static void cargarPasajeros(
            String rutaArchivo,
            GestorAgencia gestor)
            throws IOException,
            DatoInvalidoException,
            RegistroDuplicadoException {

        try (BufferedReader lector = Files.newBufferedReader(
                Path.of(rutaArchivo),
                StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                if (linea.isBlank() || linea.startsWith("#")) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length != 7) {
                    throw new DatoInvalidoException(
                            "Formato incorrecto en pasajeros.txt, línea "
                                    + numeroLinea
                    );
                }

                String rut = datos[0].trim();
                String nombre = datos[1].trim();
                String email = datos[2].trim();
                String telefono = datos[3].trim();
                String pais = datos[4].trim();
                String ciudad = datos[5].trim();
                String calle = datos[6].trim();

                Direccion direccion = new Direccion(
                        pais,
                        ciudad,
                        calle
                );

                Pasajero pasajero = new Pasajero(
                        nombre,
                        direccion,
                        email,
                        telefono,
                        rut
                );

                gestor.agregarPasajero(pasajero);
            }
        }
    }

    public static void cargarReservas(
            String rutaArchivo,
            GestorAgencia gestor)
            throws IOException,
            DatoInvalidoException,
            RegistroDuplicadoException,
            RegistroNoEncontradoException,
            CupoNoDisponibleException,
            GuiaNoDisponibleException {

        try (BufferedReader lector = Files.newBufferedReader(
                Path.of(rutaArchivo),
                StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                if (linea.isBlank() || linea.startsWith("#")) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length != 5) {
                    throw new DatoInvalidoException(
                            "Formato incorrecto en reservas.txt, línea "
                                    + numeroLinea
                    );
                }

                try {
                    String codigoReserva = datos[0].trim();
                    String rutPasajero = datos[1].trim();
                    String codigoPaquete = datos[2].trim();
                    String idioma = datos[3].trim();

                    int cantidadPersonas =
                            Integer.parseInt(datos[4].trim());

                    Pasajero pasajero =
                            gestor.buscarPasajeroPorRut(rutPasajero);

                    if (pasajero == null) {
                        throw new RegistroNoEncontradoException(
                                "No se encontró el pasajero "
                                        + rutPasajero
                                        + " indicado en reservas.txt, línea "
                                        + numeroLinea
                        );
                    }

                    gestor.realizarReserva(
                            codigoReserva,
                            pasajero,
                            codigoPaquete,
                            idioma,
                            cantidadPersonas
                    );

                } catch (NumberFormatException e) {
                    throw new DatoInvalidoException(
                            "Cantidad inválida en reservas.txt, línea "
                                    + numeroLinea
                    );
                }
            }
        }
    }

    public static void cargarGuias(String rutaArchivo,
                                   GestorAgencia gestor)
            throws IOException,
            DatoInvalidoException,
            RegistroDuplicadoException {

        try (BufferedReader lector = Files.newBufferedReader(
                Path.of(rutaArchivo),
                StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                if (linea.isBlank() || linea.startsWith("#")) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length != 9) {
                    throw new DatoInvalidoException(
                            "Formato incorrecto en guias.txt, línea "
                                    + numeroLinea
                    );
                }

                String nombre = datos[0].trim();
                String pais = datos[1].trim();
                String ciudad = datos[2].trim();
                String calle = datos[3].trim();
                String email = datos[4].trim();
                String telefono = datos[5].trim();
                String rut = datos[6].trim();
                String especialidad = datos[7].trim();
                String idioma = datos[8].trim();

                Direccion direccion = new Direccion(
                        pais,
                        ciudad,
                        calle
                );

                GuiaLocal guia = new GuiaLocal(
                        nombre,
                        direccion,
                        email,
                        telefono,
                        rut,
                        especialidad,
                        idioma
                );

                gestor.agregarGuia(guia);
            }
        }
    }
}
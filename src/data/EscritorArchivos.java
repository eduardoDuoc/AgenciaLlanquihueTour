package data;

import model.PaqueteTuristico;
import model.Pasajero;
import model.Reserva;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class EscritorArchivos {

    private EscritorArchivos() {
    }

    public static void guardarPasajeros(
            String rutaArchivo,
            List<Pasajero> pasajeros)
            throws IOException {

        Path ruta = Path.of(rutaArchivo);

        if (ruta.getParent() != null) {
            Files.createDirectories(ruta.getParent());
        }

        try (BufferedWriter escritor =
                     Files.newBufferedWriter(
                             ruta,
                             StandardCharsets.UTF_8,
                             StandardOpenOption.CREATE,
                             StandardOpenOption.TRUNCATE_EXISTING
                     )) {

            for (Pasajero pasajero : pasajeros) {

                String linea =
                        limpiar(pasajero.getRut()) + ";"
                                + limpiar(pasajero.getNombre()) + ";"
                                + limpiar(pasajero.getEmail()) + ";"
                                + limpiar(pasajero.getTelefono()) + ";"
                                + limpiar(pasajero.getDireccion().getPais()) + ";"
                                + limpiar(pasajero.getDireccion().getCiudad()) + ";"
                                + limpiar(pasajero.getDireccion().getCalle());

                escritor.write(linea);
                escritor.newLine();
            }
        }
    }

    public static void guardarReservas(
            String rutaArchivo,
            List<Reserva> reservas)
            throws IOException {

        Path ruta = Path.of(rutaArchivo);

        if (ruta.getParent() != null) {
            Files.createDirectories(ruta.getParent());
        }

        try (BufferedWriter escritor =
                     Files.newBufferedWriter(
                             ruta,
                             StandardCharsets.UTF_8,
                             StandardOpenOption.CREATE,
                             StandardOpenOption.TRUNCATE_EXISTING
                     )) {

            for (Reserva reserva : reservas) {

                String linea =
                        limpiar(reserva.getCodigoReserva()) + ";"
                                + limpiar(reserva.getPasajero().getRut()) + ";"
                                + limpiar(reserva.getPaqueteTuristico().getCodigo()) + ";"
                                + limpiar(reserva.getIdioma()) + ";"
                                + reserva.getCantidadPersonas();

                escritor.write(linea);
                escritor.newLine();
            }
        }
    }

    public static void guardarPaquetes(
            String rutaArchivo,
            List<PaqueteTuristico> paquetes)
            throws IOException {

        Path ruta = Path.of(rutaArchivo);

        if (ruta.getParent() != null) {
            Files.createDirectories(ruta.getParent());
        }

        try (BufferedWriter escritor =
                     Files.newBufferedWriter(
                             ruta,
                             StandardCharsets.UTF_8,
                             StandardOpenOption.CREATE,
                             StandardOpenOption.TRUNCATE_EXISTING
                     )) {

            for (PaqueteTuristico paquete : paquetes) {

                String linea =
                        limpiar(paquete.getCodigo()) + ";"
                                + limpiar(paquete.getNombre()) + ";"
                                + limpiar(paquete.getDescripcion()) + ";"
                                + paquete.getPrecio() + ";"
                                + paquete.getCupoMaximo() + ";"
                                + limpiar(paquete.getItinerario().getLugarSalida()) + ";"
                                + limpiar(paquete.getItinerario().getHoraSalida()) + ";"
                                + limpiar(paquete.getItinerario().getLugarLlegada()) + ";"
                                + limpiar(paquete.getItinerario().getHoraLlegada());

                escritor.write(linea);
                escritor.newLine();
            }
        }
    }

    private static String limpiar(String texto) {

        if (texto == null) {
            return "";
        }

        return texto
                .replace(";", ",")
                .replace("\n", " ")
                .replace("\r", " ")
                .trim();
    }
}
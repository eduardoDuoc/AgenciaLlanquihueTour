package service;

import model.*;

import java.util.ArrayList;
import java.util.List;

import exceptions.*;
import interfaces.Registrable;

public class GestorAgencia {

    private List<Pasajero> pasajeros;
    private List<PaqueteTuristico> paquetes;
    private List<GuiaLocal> guias;
    private List<Reserva> reservas;
    private List<Registrable> registros;

    public GestorAgencia() {
        pasajeros = new ArrayList<>();
        paquetes = new ArrayList<>();
        guias = new ArrayList<>();
        reservas = new ArrayList<>();
        registros = new ArrayList<>();

    }

    public void agregarPasajero(Pasajero pasajero)
            throws DatoInvalidoException, RegistroDuplicadoException {

        if (pasajero == null) {
            throw new DatoInvalidoException(
                    "El pasajero no puede ser nulo."
            );
        }

        if (pasajero.getNombre() == null ||
                pasajero.getNombre().isBlank()) {

            throw new DatoInvalidoException(
                    "El nombre del pasajero es obligatorio."
            );
        }

        if (pasajero.getRut() == null ||
                pasajero.getRut().isBlank()) {

            throw new DatoInvalidoException(
                    "El RUT del pasajero es obligatorio."
            );
        }

        if (buscarPasajeroPorRut(pasajero.getRut()) != null) {
            throw new RegistroDuplicadoException(
                    "Ya existe un pasajero con el RUT "
                            + pasajero.getRut()
            );
        }

        pasajeros.add(pasajero);
        registros.add(pasajero);
    }

    public void agregarPaquete(PaqueteTuristico paquete)
            throws DatoInvalidoException, RegistroDuplicadoException {

        if (paquete == null) {
            throw new DatoInvalidoException(
                    "El paquete turístico no puede ser nulo."
            );
        }

        if (paquete.getCodigo() == null ||
                paquete.getCodigo().isBlank()) {

            throw new DatoInvalidoException(
                    "El código del paquete es obligatorio."
            );
        }

        if (paquete.getNombre() == null ||
                paquete.getNombre().isBlank()) {

            throw new DatoInvalidoException(
                    "El nombre del paquete es obligatorio."
            );
        }

        if (paquete.getPrecio() <= 0) {
            throw new DatoInvalidoException(
                    "El precio debe ser mayor que cero."
            );
        }

        if (paquete.getCupoMaximo() <= 0) {
            throw new DatoInvalidoException(
                    "El cupo máximo debe ser mayor que cero."
            );
        }

        if (buscarPaquetePorCodigo(paquete.getCodigo()) != null) {
            throw new RegistroDuplicadoException(
                    "Ya existe un paquete con el código "
                            + paquete.getCodigo()
            );
        }

        paquetes.add(paquete);
        registros.add(paquete);
    }

    public void agregarGuia(GuiaLocal guia)
            throws DatoInvalidoException, RegistroDuplicadoException {

        if (guia == null) {
            throw new DatoInvalidoException(
                    "El guía no puede ser nulo."
            );
        }

        if (guia.getNombre() == null || guia.getNombre().isBlank()) {
            throw new DatoInvalidoException(
                    "El nombre del guía es obligatorio."
            );
        }

        if (guia.getRut() == null || guia.getRut().isBlank()) {
            throw new DatoInvalidoException(
                    "El RUT del guía es obligatorio."
            );
        }

        if (guia.getIdioma() == null ||
                (!guia.getIdioma().equalsIgnoreCase("Español") &&
                        !guia.getIdioma().equalsIgnoreCase("Inglés") &&
                        !guia.getIdioma().equalsIgnoreCase("Chino"))) {

            throw new DatoInvalidoException(
                    "El idioma del guía debe ser Español, Inglés o Chino."
            );
        }

        for (GuiaLocal guiaRegistrado : guias) {
            if (guiaRegistrado.getRut().equalsIgnoreCase(guia.getRut())) {
                throw new RegistroDuplicadoException(
                        "Ya existe un guía con el RUT " + guia.getRut()
                );
            }
        }

        guias.add(guia);
    }

    public List<Registrable> getRegistros() {
        return registros;
    }

    public Pasajero buscarPasajeroPorRut(String rut) {
        for (Pasajero pasajero : pasajeros) {
            if (pasajero.getRut().equalsIgnoreCase(rut)) {
                return pasajero;
            }
        }

        return null;
    }

    public GuiaLocal buscarGuiaPorIdioma(String idioma) {

        for (GuiaLocal guia : guias) {

            if (guia.getIdioma().equalsIgnoreCase(idioma)) {
                return guia;
            }

        }

        return null;
    }

    public PaqueteTuristico buscarPaquetePorCodigo(String codigo) {
        for (PaqueteTuristico paquete : paquetes) {
            if (paquete.getCodigo().equalsIgnoreCase(codigo)) {
                return paquete;
            }
        }

        return null;
    }

    public Reserva buscarReservaPorCodigo(String codigo) {
        for (Reserva reserva : reservas) {
            if (reserva.getCodigoReserva().equalsIgnoreCase(codigo)) {
                return reserva;
            }
        }

        return null;
    }

    public Reserva realizarReserva(String codigoReserva,
                                   Pasajero pasajero,
                                   String codigoPaquete,
                                   String idioma,
                                   int cantidadPersonas)
            throws DatoInvalidoException,
            RegistroDuplicadoException,
            RegistroNoEncontradoException,
            CupoNoDisponibleException,
            GuiaNoDisponibleException {

        if (codigoReserva == null || codigoReserva.isBlank()) {
            throw new DatoInvalidoException(
                    "El código de la reserva es obligatorio."
            );
        }

        if (buscarReservaPorCodigo(codigoReserva) != null) {
            throw new RegistroDuplicadoException(
                    "Ya existe una reserva con el código "
                            + codigoReserva
            );
        }

        if (pasajero == null) {
            throw new DatoInvalidoException(
                    "Debe seleccionar un pasajero."
            );
        }

        if (cantidadPersonas <= 0) {
            throw new DatoInvalidoException(
                    "La cantidad de personas debe ser mayor que cero."
            );
        }

        if (idioma == null ||
                (!idioma.equalsIgnoreCase("Español") &&
                        !idioma.equalsIgnoreCase("Inglés") &&
                        !idioma.equalsIgnoreCase("Chino"))) {

            throw new DatoInvalidoException(
                    "El idioma seleccionado no es válido."
            );
        }

        PaqueteTuristico paquete =
                buscarPaquetePorCodigo(codigoPaquete);

        if (paquete == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró el paquete " + codigoPaquete
            );
        }

        if (cantidadPersonas > paquete.getCuposDisponibles()) {
            throw new CupoNoDisponibleException(
                    "No existen cupos suficientes. Disponibles: "
                            + paquete.getCuposDisponibles()
            );
        }

        GuiaLocal guia = buscarGuiaPorIdioma(idioma);

        if (guia == null) {
            throw new GuiaNoDisponibleException(
                    "No existe un guía disponible para el idioma "
                            + idioma
            );
        }

        paquete.descontarCupos(cantidadPersonas);

        Reserva reserva = new Reserva(
                codigoReserva,
                idioma,
                cantidadPersonas,
                paquete,
                pasajero,
                guia
        );

        reservas.add(reserva);
        registros.add(reserva);

        return reserva;
    }

    public void modificarPasajero(String rut,
                                  String nuevoNombre,
                                  String nuevoTelefono,
                                  String nuevoEmail,
                                  Direccion nuevaDireccion)
            throws RegistroNoEncontradoException, DatoInvalidoException {

        Pasajero pasajero = buscarPasajeroPorRut(rut);

        if (pasajero == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró un pasajero con el RUT " + rut
            );
        }

        if (nuevoNombre == null || nuevoNombre.isBlank()) {
            throw new DatoInvalidoException(
                    "El nombre no puede estar vacío."
            );
        }

        if (nuevoTelefono == null || nuevoTelefono.isBlank()) {
            throw new DatoInvalidoException(
                    "El teléfono no puede estar vacío."
            );
        }

        if (nuevoEmail == null ||
                nuevoEmail.isBlank() ||
                !nuevoEmail.contains("@")) {

            throw new DatoInvalidoException(
                    "El correo electrónico no es válido."
            );
        }

        if (nuevaDireccion == null) {
            throw new DatoInvalidoException(
                    "La dirección no puede estar vacía."
            );
        }

        pasajero.setNombre(nuevoNombre);
        pasajero.setTelefono(nuevoTelefono);
        pasajero.setEmail(nuevoEmail);
        pasajero.setDireccion(nuevaDireccion);
    }

    public void modificarPaquete(String codigo,
                                 String nuevoNombre,
                                 String nuevaDescripcion,
                                 double nuevoPrecio,
                                 int nuevoCupoMaximo,
                                 String nuevaHoraSalida,
                                 Itinerario nuevoItinerario)
            throws RegistroNoEncontradoException, DatoInvalidoException {

        PaqueteTuristico paquete = buscarPaquetePorCodigo(codigo);

        if (paquete == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró el paquete con el código " + codigo
            );
        }

        if (nuevoNombre == null || nuevoNombre.isBlank()) {
            throw new DatoInvalidoException(
                    "El nombre del paquete no puede estar vacío."
            );
        }

        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new DatoInvalidoException(
                    "La descripción no puede estar vacía."
            );
        }

        if (nuevoPrecio <= 0) {
            throw new DatoInvalidoException(
                    "El precio debe ser mayor que cero."
            );
        }

        if (nuevaHoraSalida == null || nuevaHoraSalida.isBlank()) {
            throw new DatoInvalidoException(
                    "La hora de salida es obligatoria."
            );
        }

        if (nuevoItinerario == null) {
            throw new DatoInvalidoException(
                    "El itinerario no puede estar vacío."
            );
        }

        paquete.actualizarCupoMaximo(nuevoCupoMaximo);
        paquete.setNombre(nuevoNombre);
        paquete.setDescripcion(nuevaDescripcion);
        paquete.setPrecio(nuevoPrecio);
        paquete.setHoraSalida(nuevaHoraSalida);
        paquete.setItinerario(nuevoItinerario);
    }

    public void modificarReserva(String codigoReserva,
                                 String nuevoCodigoPaquete,
                                 int nuevaCantidadPersonas,
                                 String nuevoIdioma)
            throws RegistroNoEncontradoException,
            DatoInvalidoException,
            CupoNoDisponibleException,
            GuiaNoDisponibleException {

        Reserva reserva = buscarReservaPorCodigo(codigoReserva);

        if (reserva == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró la reserva con el código " + codigoReserva
            );
        }

        if (nuevaCantidadPersonas <= 0) {
            throw new DatoInvalidoException(
                    "La cantidad de personas debe ser mayor que cero."
            );
        }

        if (nuevoIdioma == null ||
                (!nuevoIdioma.equalsIgnoreCase("Español") &&
                        !nuevoIdioma.equalsIgnoreCase("Inglés") &&
                        !nuevoIdioma.equalsIgnoreCase("Chino"))) {

            throw new DatoInvalidoException(
                    "El idioma debe ser Español, Inglés o Chino."
            );
        }

        PaqueteTuristico nuevoPaquete =
                buscarPaquetePorCodigo(nuevoCodigoPaquete);

        if (nuevoPaquete == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró el paquete con el código "
                            + nuevoCodigoPaquete
            );
        }

        GuiaLocal nuevoGuia = buscarGuiaPorIdioma(nuevoIdioma);

        if (nuevoGuia == null) {
            throw new GuiaNoDisponibleException(
                    "No existe un guía disponible para el idioma "
                            + nuevoIdioma
            );
        }

        PaqueteTuristico paqueteAnterior =
                reserva.getPaqueteTuristico();

        int cantidadAnterior = reserva.getCantidadPersonas();

        boolean mismoPaquete =
                paqueteAnterior.getCodigo().equalsIgnoreCase(
                        nuevoPaquete.getCodigo()
                );

        if (mismoPaquete) {

            int diferencia =
                    nuevaCantidadPersonas - cantidadAnterior;

            if (diferencia > 0) {
                nuevoPaquete.descontarCupos(diferencia);

            } else if (diferencia < 0) {
                nuevoPaquete.devolverCupos(-diferencia);
            }

        } else {

            if (nuevaCantidadPersonas >
                    nuevoPaquete.getCuposDisponibles()) {

                throw new CupoNoDisponibleException(
                        "El nuevo paquete solo tiene "
                                + nuevoPaquete.getCuposDisponibles()
                                + " cupos disponibles."
                );
            }

            nuevoPaquete.descontarCupos(nuevaCantidadPersonas);
            paqueteAnterior.devolverCupos(cantidadAnterior);
        }

        reserva.setPaqueteTuristico(nuevoPaquete);
        reserva.setCantidadPersonas(nuevaCantidadPersonas);
        reserva.setIdioma(nuevoIdioma);
        reserva.setGuiaAsignado(nuevoGuia);
    }

    public String generarCodigoReserva() {

        int numero = reservas.size() + 1;
        String codigo;

        do {
            codigo = String.format("RES-%03d", numero);
            numero++;
        } while (buscarReservaPorCodigo(codigo) != null);

        return codigo;
    }

    public String mostrarRegistrosPolimorficos() {

        StringBuilder resultado = new StringBuilder();

        for (Registrable registro : registros) {

            if (registro instanceof Pasajero) {

                Pasajero pasajero = (Pasajero) registro;

                resultado.append("TIPO: PASAJERO\n");
                resultado.append(pasajero);

            } else if (registro instanceof PaqueteTuristico) {

                PaqueteTuristico paquete = (PaqueteTuristico) registro;

                resultado.append("TIPO: PAQUETE TURÍSTICO\n");
                resultado.append(paquete);

            } else if (registro instanceof Reserva) {

                Reserva reserva = (Reserva) registro;

                resultado.append("TIPO: RESERVA\n");
                resultado.append(reserva);
            }

            resultado.append("\n\n");
        }

        return resultado.toString();
    }

    public List<Pasajero> getPasajeros() {
        return pasajeros;
    }

    public List<PaqueteTuristico> getPaquetes() {
        return paquetes;
    }

    public List<GuiaLocal> getGuias() {
        return guias;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
package model;

import exceptions.CupoNoDisponibleException;
import exceptions.DatoInvalidoException;
import interfaces.Registrable;

public class PaqueteTuristico implements Registrable {

    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cupoMaximo;
    private int cuposDisponibles;
    private String horaSalida;
    private Itinerario itinerario;

    public PaqueteTuristico(String codigo, String nombre, String descripcion,
                            double precio, int cupoMaximo,
                            String horaSalida, Itinerario itinerario) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cupoMaximo = cupoMaximo;
        this.cuposDisponibles = cupoMaximo;
        this.horaSalida = horaSalida;
        this.itinerario = itinerario;

    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public Itinerario getItinerario() {
        return itinerario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public void setItinerario(Itinerario itinerario) {
        this.itinerario = itinerario;
    }

    public String obtenerEstado() {
        if (cuposDisponibles > 0) {
            return "DISPONIBLE";
        }

        return "AGOTADO";
    }

    public void descontarCupos(int cantidadPersonas)
            throws DatoInvalidoException, CupoNoDisponibleException {

        if (cantidadPersonas <= 0) {
            throw new DatoInvalidoException(
                    "La cantidad de personas debe ser mayor que cero."
            );
        }

        if (cantidadPersonas > cuposDisponibles) {
            throw new CupoNoDisponibleException(
                    "No existen cupos suficientes. Disponibles: "
                            + cuposDisponibles
            );
        }

        cuposDisponibles -= cantidadPersonas;
    }

    public void devolverCupos(int cantidadPersonas)
            throws DatoInvalidoException {

        if (cantidadPersonas <= 0) {
            throw new DatoInvalidoException(
                    "La cantidad de cupos a devolver debe ser mayor que cero."
            );
        }

        if (cuposDisponibles + cantidadPersonas > cupoMaximo) {
            throw new DatoInvalidoException(
                    "No se pueden devolver más cupos que el máximo del paquete."
            );
        }

        cuposDisponibles += cantidadPersonas;
    }

    public void actualizarCupoMaximo(int nuevoCupoMaximo)
            throws DatoInvalidoException {

        int cuposReservados = cupoMaximo - cuposDisponibles;

        if (nuevoCupoMaximo <= 0) {
            throw new DatoInvalidoException(
                    "El cupo máximo debe ser mayor que cero."
            );
        }

        if (nuevoCupoMaximo < cuposReservados) {
            throw new DatoInvalidoException(
                    "El nuevo cupo máximo no puede ser menor que los "
                            + cuposReservados + " cupos ya reservados."
            );
        }

        this.cupoMaximo = nuevoCupoMaximo;
        this.cuposDisponibles = nuevoCupoMaximo - cuposReservados;
    }

    @Override
    public void registrar() {
        System.out.println("Paquete turístico registrado: " + codigo);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
                "\nNombre: " + nombre +
                "\nDescripción: " + descripcion +
                "\nPrecio: $" + precio +
                "\nCupos disponibles: " + cuposDisponibles +
                "\nHora de salida: " + horaSalida +
                "\nEstado: " + obtenerEstado();
    }
}

package model;

import interfaces.Registrable;

public class Reserva implements Registrable {

    private String codigoReserva;
    private Pasajero pasajero;
    private PaqueteTuristico paqueteTuristico;
    private GuiaLocal guiaAsignado;
    private int cantidadPersonas;
    private String idioma;

    public Reserva(String codigoReserva, String idioma, int cantidadPersonas, PaqueteTuristico paqueteTuristico, Pasajero pasajero, GuiaLocal guiaAsignado) {
        this.codigoReserva = codigoReserva;
        this.idioma = idioma;
        this.cantidadPersonas = cantidadPersonas;
        this.paqueteTuristico = paqueteTuristico;
        this.pasajero = pasajero;
        this.guiaAsignado = guiaAsignado;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public String getIdioma() {
        return idioma;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public GuiaLocal getGuiaAsignado() {
        return guiaAsignado;
    }

    public PaqueteTuristico getPaqueteTuristico() {
        return paqueteTuristico;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public void setPaqueteTuristico(PaqueteTuristico paqueteTuristico) {
        this.paqueteTuristico = paqueteTuristico;
    }

    public void setGuiaAsignado(GuiaLocal guiaAsignado) {
        this.guiaAsignado = guiaAsignado;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "codigoReserva='" + codigoReserva + '\'' +
                ", pasajero=" + pasajero +
                ", paqueteTuristico=" + paqueteTuristico +
                ", guiaAsignado=" + guiaAsignado +
                ", cantidadPersonas=" + cantidadPersonas +
                ", idioma='" + idioma + '\'' +
                '}';
    }

    @Override
    public void registrar() {
        System.out.println("Reserva registrada: " + codigoReserva);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }
}

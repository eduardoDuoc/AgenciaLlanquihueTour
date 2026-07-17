package model;

public class Itinerario {

    private String lugarSalida;
    private String horaSalida;
    private String lugarLlegada;
    private String horaLlegada;

    public Itinerario(String lugarSalida, String horaSalida, String lugarLlegada, String horaLlegada) {
        this.lugarSalida = lugarSalida;
        this.horaSalida = horaSalida;
        this.lugarLlegada = lugarLlegada;
        this.horaLlegada = horaLlegada;
    }

    public String getLugarSalida() {
        return lugarSalida;
    }

    public void setLugarSalida(String lugarSalida) {
        this.lugarSalida = lugarSalida;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getLugarLlegada() {
        return lugarLlegada;
    }

    public void setLugarLlegada(String lugarLlegada) {
        this.lugarLlegada = lugarLlegada;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    @Override
    public String toString() {
        return "Lugar de salida: " + lugarSalida +
                "\nHora de salida: " + horaSalida +
                "\nLugar de llegada: " + lugarLlegada +
                "\nHora de llegada: " + horaLlegada;
    }
}
package model;

public class GuiaLocal extends Persona {

    private String especialidad;
    private String idioma;

    public GuiaLocal(String nombre, Direccion direccion, String email, String telefono, String rut, String especialidad, String idioma) {
        super(nombre, direccion, email, telefono, rut);
        this.especialidad = especialidad;
        this.idioma = idioma;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "=== Guía Local ===\n" +
                super.toString() +
                "\nEspecialidad: " + especialidad +
                "\nIdioma: " + idioma;
    }
}

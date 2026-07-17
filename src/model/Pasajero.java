package model;

import interfaces.Registrable;

public class Pasajero extends Persona implements Registrable {


    public Pasajero(String nombre, Direccion direccion, String email, String telefono, String rut) {
        super(nombre, direccion, email, telefono, rut);
    }

    @Override
    public String toString() {
        return "=== Pasajero ===\n" + super.toString();
    }

    @Override
    public void registrar() {
        System.out.println("Pasajero registrado: " + getRut());
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }
}

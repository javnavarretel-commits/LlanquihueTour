package model;

public class GuiaTuristico extends Empleado {

    private String especialidad;

    public GuiaTuristico(String nombre, String rut, String correo,
                         String telefono, Direccion direccion,
                         String cargo, double sueldo,
                         String especialidad) {

        super(nombre, rut, correo, telefono, direccion, cargo, sueldo);

        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "GuiaTuristico{" +
                "datos=" + super.toString() +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Resumen del guia turistico:");
        System.out.println(toString());
    }
}

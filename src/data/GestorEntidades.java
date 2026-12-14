package data;

import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.Empleado;

import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
        System.out.println("Entidad agregada correctamente.");
    }

    public void mostrarEntidades() {

        for (Registrable entidad : entidades) {

            entidad.mostrarResumen();

            if (entidad instanceof GuiaTuristico) {
                System.out.println("Tipo: Guia turistico");

            } else if (entidad instanceof Vehiculo) {
                System.out.println("Tipo: Vehiculo");

            } else if (entidad instanceof Empleado) {
                System.out.println("Tipo: Empleado");

            } else {
                System.out.println("Tipo: Persona");
            }

            System.out.println("----------------------");
        }
    }
        public String obtenerResumenEntidades() {

            String resumen = "";

            for (Registrable entidad : entidades) {

                resumen += entidad.toString() + "\n";

                if (entidad instanceof GuiaTuristico) {
                    resumen += "Tipo: Guia turistico\n";

                } else if (entidad instanceof Vehiculo) {
                    resumen += "Tipo: Vehiculo\n";

                } else if (entidad instanceof Empleado) {
                    resumen += "Tipo: Empleado\n";

                } else {
                    resumen += "Tipo: Persona\n";
                }

                resumen += "----------------------\n";
            }

            if (resumen.equals("")) {
                return "No hay entidades registradas.";
            }

            return resumen;
        }
    }

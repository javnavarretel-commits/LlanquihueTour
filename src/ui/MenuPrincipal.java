package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import model.Vehiculo;
import javax.swing.JOptionPane;
import model.Direccion;

public class MenuPrincipal {

    private GestorEntidades gestor;

    public MenuPrincipal() {
        gestor = new GestorEntidades();
    }

    public void mostrarMenu() {

        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "LLANQUIHUE TOUR\n\n" +
                            "1. Registrar Guia Turistico\n" +
                            "2. Registrar Vehiculo\n" +
                            "3. Mostrar Entidades\n" +
                            "4. Salir\n\n" +
                            "Seleccione una opcion:"
            ));

            switch (opcion) {

                case 1:
                    registrarGuia();
                    break;

                case 2:
                    registrarVehiculo();
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, gestor.obtenerResumenEntidades());
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "Gracias por utilizar LlanquihueTour");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");

            }

        } while (opcion != 4);

    }

        public void registrarGuia() {

            String nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
            String rut = JOptionPane.showInputDialog("Ingrese el RUT:");
            String correo = JOptionPane.showInputDialog("Ingrese el correo:");
            String telefono = JOptionPane.showInputDialog("Ingrese el telefono:");

            String calle = JOptionPane.showInputDialog("Ingrese la calle:");
            String numero = JOptionPane.showInputDialog("Ingrese el numero:");
            String comuna = JOptionPane.showInputDialog("Ingrese la comuna:");
            String region = JOptionPane.showInputDialog("Ingrese la region:");

            String cargo = JOptionPane.showInputDialog("Ingrese el cargo:");
            double sueldo = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese el sueldo:")
            );

            String especialidad = JOptionPane.showInputDialog("Ingrese la especialidad:");

            Direccion direccion = new Direccion(calle, numero, comuna, region);

            GuiaTuristico guia = new GuiaTuristico(
                    nombre, rut, correo, telefono,
                    direccion, cargo, sueldo, especialidad
            );

            gestor.agregarEntidad(guia);

            JOptionPane.showMessageDialog(null, "Guia turistico registrado correctamente.");
        }
    public void registrarVehiculo() {

        String patente = JOptionPane.showInputDialog("Ingrese la patente:");
        String marca = JOptionPane.showInputDialog("Ingrese la marca:");
        String modelo = JOptionPane.showInputDialog("Ingrese el modelo:");

        int anio = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese el año:")
        );

        Vehiculo vehiculo = new Vehiculo(patente, marca, modelo, anio);

        gestor.agregarEntidad(vehiculo);

        JOptionPane.showMessageDialog(null, "Vehiculo registrado correctamente.");
    }

}

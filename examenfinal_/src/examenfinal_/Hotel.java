/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenfinal_;

import javax.swing.JOptionPane;

/**
 *
 * @author pipe-
 */
public class Hotel {
    private Habitacion[][] habitaciones;

    public Hotel(int pisos, int habitacionesPorPiso) {
        habitaciones = new Habitacion[pisos][habitacionesPorPiso];
        precargarHabitaciones();
    }

    public void precargarHabitaciones() {
        int num = 101;
        for (int i = 0; i < habitaciones.length; i++) {
            for (int b = 0; b < habitaciones[i].length; b++) {
                String tipo = (b % 2 == 0) ? "Simple" : "Doble";
                double precio = (tipo.equals("Simple")) ? 40 : 60;
                String estado = "Libre";
                habitaciones[i][b] = new Habitacion(num, tipo, precio, estado);
                num++;
            }
        }
    }

    public void mostrarHabitaciones() {
        String mensaje = "";
        for (int i = habitaciones.length - 1; i >= 0; i--) {
            mensaje += "Piso " + (i + 1) + "\n";
            for (int b = 0; b < habitaciones[i].length; b++) {
                mensaje += habitaciones[i][b].toString()+ "\n";
            }
            mensaje += "--------------------------\n";
        }
        JOptionPane.showMessageDialog(null, mensaje);
    }

    public void modificarHabitacion() {
        
 int num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de habitación a modificar:"));
    for (int i = 0; i < habitaciones.length; i++) {
        for (int b = 0; b < habitaciones[i].length; b++) {
            if (habitaciones[i][b].getNumero() == num) {

                String tipo = JOptionPane.showInputDialog("Nuevo tipo:");
                double precio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:"));
                String estado = JOptionPane.showInputDialog("Nuevo estado (Libre, Ocupada, Sucia):").toLowerCase();

               
                if (estado.equals("libre") || estado.equals("ocupada") || estado.equals("ocupado")
                    || estado.equals("sucia") || estado.equals("sucio")) {

                    habitaciones[i][b].setTipo(tipo);
                    habitaciones[i][b].setPrecio(precio);
                    habitaciones[i][b].setEstado(estado); 

                    JOptionPane.showMessageDialog(null, "Habitación modificada.");
                } else {
                    JOptionPane.showMessageDialog(null, "Estado inválido. No se realizaron cambios.");
                }
                return;
            }
        }
    }
    JOptionPane.showMessageDialog(null, "Habitación no encontrada.");
}

    

    public void resumenHotel() {
        int libres = 0, ocupadas = 0, sucias = 0;
        double ganancia = 0;
        int total = habitaciones.length * habitaciones[0].length;

        for (int i = 0; i < habitaciones.length; i++) {
            for (int b = 0; b < habitaciones[i].length; b++) {
                String estado = habitaciones[i][b].getEstado();
                switch (estado.toLowerCase()) {
                    case "libre": libres++; break;
                    case "ocupada": ocupadas++; ganancia += habitaciones[i][b].getPrecio(); break;
                    case "sucia": sucias++; break;
                }
            }
        }

        String resumen = "Resumen del Hotel:\n" +
                "Habitaciones Libres: " + libres + " (" + ((libres * 100)/ total) + "%)\n" +
                "Habitaciones Ocupadas: " + ocupadas + " (" + ((ocupadas * 100) / total) + "%)\n" +
                "Habitaciones Sucias: " + sucias + " (" + ((sucias * 100) / total) + "%)\n" +
                "Ganancia actual: $" + ganancia;

        JOptionPane.showMessageDialog(null, resumen);
    }}

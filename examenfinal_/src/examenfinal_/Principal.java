/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenfinal_;

import javax.swing.JOptionPane;

/**
 *
 * @author pipe-
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
      menuinicio();
   
        
    }
    public static  void menuinicio(){
         Hotel hotel = new Hotel(3, 5); // 3 pisos, 5 habitaciones por piso
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "Seleccione una opción:\n" +
                "1. Ver habitaciones\n" +
                "2. Modificar habitación\n" +
                "3. Ver resumen del hotel\n" +
                "4. Salir"
            ));

            switch(opcion) {
                
                case 1: hotel.mostrarHabitaciones(); break;
                case 2: hotel.modificarHabitacion(); break;
                case 3: hotel.resumenHotel(); break;
                case 4: JOptionPane.showMessageDialog(null, "Saliendo del sistema..."); break;
                default: JOptionPane.showMessageDialog(null, "Opción no válida");
            }

        } while(opcion != 4);
    }
    
}

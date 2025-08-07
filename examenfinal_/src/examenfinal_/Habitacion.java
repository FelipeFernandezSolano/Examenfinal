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
public class Habitacion {
 //variables
    private int numero;
    private String tipo;
    private double precio;
    private String estado;

    
    //constructores 
    public Habitacion() {
    }
    
    

    public Habitacion(int numero, String tipo, double precio, String estado) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.estado = estado;
    }
    // gets
    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public String getEstado() {
        return estado;
    }
    // seters

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setEstado(String estado) {
       estado = estado.toLowerCase();

    if (estado.equals("libre")) {
        this.estado = "Libre";
    } else if (estado.equals("ocupada") || estado.equals("ocupado")) {
        this.estado = "Ocupada";
    } else if (estado.equals("sucia") || estado.equals("sucio")) {
        this.estado = "Sucia";
    } else {
        JOptionPane.showMessageDialog(null, "Estado inválido. Solo se permite: Libre, Ocupada, Sucia.");
    }
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    
    // to string

    @Override
    public String toString() {
        return "Habitacion " + " numero=" + numero + ", tipo=" + tipo + ", precio=  $"  + precio + ", estado=" + estado ;
    }
    
    

   
}

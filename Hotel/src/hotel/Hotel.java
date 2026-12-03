/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotel;

import javax.swing.JOptionPane;

/**
 *
 * @author carla
 */
public class Hotel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Primero se cargan tdas las habitaciones del hootell
        Gestion.precargarHabitaciones();
        
    int opt;
 //El menu se repite hasta que el usuario eliga el 4 y salga      
    do {
            opt = Integer.parseInt(JOptionPane.showInputDialog("""
                                                               ===SITEMA DE RESERVAS HOTEL===
                                                               1- Ver Habitaciones.
                                                               2- Reservar Habitaciones.
                                                               3- Modificar Habitacion.
                                                               4- Salir del sistema."""));
                                                               
            
    switch (opt) {  //Segun el numero que ponga se va a cada opcioon
    case 1: 
        Gestion.mostrarHabitaciones();
    break;
    case 2: 
        Gestion.modificarHabitacion();
    break;
    case 3: 
        Gestion.mostrarResumen();
    break;
    case 4: 
        JOptionPane.showMessageDialog(null, "Gracias por usar el sistema.");
    break;
    default:
        JOptionPane.showMessageDialog(null, "La opcion: " + opt + " no es valida.");
            }

        } while (opt != 4);
    }

 }
        
                    
  

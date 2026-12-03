/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

import javax.swing.JOptionPane;
/**
 *
 * @author carla
 */
        public class Gestion { // El hotel es una matriz, las filas son los pisos y las columnas las habitaciones
        private static Habitacion hotel[][] = new Habitacion[5][5];
/// Aqui se meten todas las habitaciones como vienen en la tabla del caso
        public static void precargarHabitaciones() {
        // Piso 1
        hotel[0][0] = new Habitacion(101, EstadoHabitacion.Libre, TipoHabitacion.Simple, 30);
        hotel[0][1] = new Habitacion(102, EstadoHabitacion.Libre, TipoHabitacion.Doble, 30);
        hotel[0][2] = new Habitacion(103, EstadoHabitacion.Libre, TipoHabitacion.Simple, 30);
        hotel[0][3] = new Habitacion(104, EstadoHabitacion.Libre, TipoHabitacion.Doble, 30);
        hotel[0][4] = new Habitacion(105, EstadoHabitacion.Sucia, TipoHabitacion.Simple, 40);
        // Piso 2
        hotel[1][0] = new Habitacion(201, EstadoHabitacion.Libre, TipoHabitacion.Simple, 40);
        hotel[1][1] = new Habitacion(202, EstadoHabitacion.Libre, TipoHabitacion.Doble, 40);
        hotel[1][2] = new Habitacion(203, EstadoHabitacion.Libre, TipoHabitacion.Simple, 40);
        hotel[1][3] = new Habitacion(204, EstadoHabitacion.Libre, TipoHabitacion.Doble, 40);
        hotel[1][4] = new Habitacion(205, EstadoHabitacion.Sucia, TipoHabitacion.Simple, 40);
        // Piso 3
        hotel[2][0] = new Habitacion(301, EstadoHabitacion.Sucia, TipoHabitacion.Doble, 50);
        hotel[2][1] = new Habitacion(302, EstadoHabitacion.Libre, TipoHabitacion.Doble, 60);
        hotel[2][2] = new Habitacion(303, EstadoHabitacion.Libre, TipoHabitacion.Simple, 40);
        hotel[2][3] = new Habitacion(304, EstadoHabitacion.Libre, TipoHabitacion.Doble, 30);
        hotel[2][4] = new Habitacion(305, EstadoHabitacion.Sucia, TipoHabitacion.Simple, 40);
        // Piso 4
        hotel[3][0] = new Habitacion(401, EstadoHabitacion.Ocupada, TipoHabitacion.Simple, 50);
        hotel[3][1] = new Habitacion(402, EstadoHabitacion.Libre, TipoHabitacion.Doble, 60);
        hotel[3][2] = new Habitacion(403, EstadoHabitacion.Libre, TipoHabitacion.Simple, 40);
        hotel[3][3] = new Habitacion(404, EstadoHabitacion.Libre, TipoHabitacion.Doble, 40);
        hotel[3][4] = new Habitacion(405, EstadoHabitacion.Sucia, TipoHabitacion.Simple, 40);
        // Piso 5
        hotel[4][0] = new Habitacion(501, EstadoHabitacion.Libre, TipoHabitacion.Simple, 50);
        hotel[4][1] = new Habitacion(502, EstadoHabitacion.Libre, TipoHabitacion.Doble, 60);
        hotel[4][2] = new Habitacion(503, EstadoHabitacion.Libre, TipoHabitacion.Simple, 40);
        hotel[4][3] = new Habitacion(504, EstadoHabitacion.Libre, TipoHabitacion.Doble, 40);
        hotel[4][4] = new Habitacion(505, EstadoHabitacion.Sucia, TipoHabitacion.Simple, 40);
    }
//Muestra todo el hotel, del piso 5 hasta la parte de abajo, como se muestra en la tabla
        public static void mostrarHabitaciones() {
        String resultado = "";  //Este for  va al reves para que para que el psio 5 salga arriba
        for (int i = hotel.length - 1; i >= 0; i--) {
            resultado += "Piso " + (i + 1) + ": ";
            for (int j = 0; j < hotel[i].length; j++) {
                resultado += "[" + hotel[i][j].obtenerDatos() + "] ";
            }
            resultado += "\n";
        }
        JOptionPane.showMessageDialog(null, resultado);
    }

        public static void modificarHabitacion() {  //Busca una habitacion por su numero y le cambia el estado, tipo y precio.
        int numeroBuscar = Integer.parseInt(JOptionPane.showInputDialog(
                "Ingrese el numero de la habitacion:")); //Esto es para saber si la encuentra o no
        boolean encontrado = false;
//Se recorre todo el hotel buscando ese numero
        for (int i = 0; i < hotel.length; i++) {
            for (int j = 0; j < hotel[i].length; j++) {
                if (hotel[i][j].getNumero() == numeroBuscar) {
                
///Se pide el estado nuevo con un numero
        int opcionEstado = Integer.parseInt(JOptionPane.showInputDialog(
                            "Nuevo estado:\n1- Libre\n2- Ocupada\n3- Sucia"));
        if (opcionEstado == 1) {
                        hotel[i][j].setEstado(EstadoHabitacion.Libre);
        } else if (opcionEstado == 2) {
                        hotel[i][j].setEstado(EstadoHabitacion.Ocupada);
        } else if (opcionEstado == 3) {
                        hotel[i][j].setEstado(EstadoHabitacion.Sucia);
                    }
//Lo mismo con el tipo
        int opcionTipo = Integer.parseInt(JOptionPane.showInputDialog(
                            "Nuevo tipo:\n1- Simple\n2- Doble"));
        if (opcionTipo == 1) {
                        hotel[i][j].setTipo(TipoHabitacion.Simple);
        } else if (opcionTipo == 2) {
                        hotel[i][j].setTipo(TipoHabitacion.Doble);
                    }
//Y el precio nuevo

        double precio = Double.parseDouble(JOptionPane.showInputDialog(
                            "Nuevo precio por noche:"));
                    hotel[i][j].setPrecio(precio);

                    JOptionPane.showMessageDialog(null, "Habitacion actualizada con exito.\n"
                            + hotel[i][j].obtenerDatos());
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontro la habitacion: " + numeroBuscar);
        }
    }
//Cuenta cuantas hay de cada estado, saca el porcentaje y la ganancia
        public static void mostrarResumen() {
        int libres = 0; //Contadores que empiezan en cero
        int ocupadas = 0;
        int sucias = 0;
        int total = 0;
        double ganancia = 0;
//Se recorre todo el hotel y se va contando
        for (int i = 0; i < hotel.length; i++) {
            for (int j = 0; j < hotel[i].length; j++) {
                total++;
                if (hotel[i][j].getEstado() == EstadoHabitacion.Libre) {
                    libres++;
        } else if (hotel[i][j].getEstado() == EstadoHabitacion.Ocupada) {
                    ocupadas++;
                    ganancia += hotel[i][j].getPrecio();
        } else {
                    sucias++;
                }
            }
        }
///El porcentaje es cantidad * 100 / total. el 100.0 es para que quede conn decimas
        JOptionPane.showMessageDialog(null, "=== RESUMEN DEL HOTEL ===\n"
                + "Libres: " + libres + " (" + (libres * 100.0 / total) + "%)\n"
                + "Ocupadas: " + ocupadas + " (" + (ocupadas * 100.0 / total) + "%)\n"
                + "Sucias: " + sucias + " (" + (sucias * 100.0 / total) + "%)\n"
                + "Ganancia actual: " + ganancia + "$");
    }
}
    
    


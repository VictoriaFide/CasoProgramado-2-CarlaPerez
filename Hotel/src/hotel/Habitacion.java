/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

/**
 *
 * @author carla
 */
    public class Habitacion {
    private int numero;         //Elegi que los dats fueran privados, esto es para que solo se toquen con get y set
    private EstadoHabitacion estado;
    private TipoHabitacion tipo;
    private double precio;
 //Aqui utilice el constructor, aqui se crearan las habitaciones con todos sus datos   
    public Habitacion(int numero, EstadoHabitacion estado, TipoHabitacion tipo, double precio) {
    this.numero = numero;
    this.estado = estado;
    this.tipo = tipo;
    this.precio = precio;
    }
 // Se jusntan todos los datos enn uun solo texto para mostrarlos   
    public String obtenerDatos() {
        return numero + " " + estado + " " + tipo + " " + precio + "$";
    }
//Los Getter and Setter ayudaron, el get para leer el dato y el set para cambiarlo
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public EstadoHabitacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoHabitacion estado) {
        this.estado = estado;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public void setTipo(TipoHabitacion tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    

    
}

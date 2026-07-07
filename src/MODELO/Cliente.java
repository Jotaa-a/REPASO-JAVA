
package MODELO;

import java.util.HashSet;


public class Cliente extends Persona {
    private double puntos;
    
    public Cliente(double puntos, int id, String tipo_documento, String documento, String nombre, String apellido, String correo, int edad){
        super(id, tipo_documento, documento, nombre, apellido, correo, edad);
        this.puntos = puntos;
    }

    public double getPuntos() {
        return puntos;
    }
    
    public void setPuntos(double puntos){
        this.puntos = puntos;
    }

    @Override
    public String toString() {
        return super.toString() + """
                                  PUNTOS:          %s
                                  """.formatted(puntos); 
    }
    
    
}

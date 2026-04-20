package com.mycompany.practica1_francoheck;

/**
 * Clase abstracta que representa la identidad de cualquier vehículo en el ecosistema logístico inteligente.
 * @author Franco Heck
 */
public abstract class Vehiculo {
    /** Identificador único del vehículo */
    private int id;
    /**
     * Constructor de la clase Vehiculo.
     * @param id Identificador único que se asignará al vehículo
     */
    public Vehiculo(int id) {
        this.id = id;
    }  
    /**
     * Obtiene el identificador único del vehículo.
     * @return ID del vehículo
     */
    public int getId() {
        return id;
    }
    /**
     * Método abstracto que define el patrón de movimiento del vehículo.
     */
    public abstract void patronMovimiento();
}

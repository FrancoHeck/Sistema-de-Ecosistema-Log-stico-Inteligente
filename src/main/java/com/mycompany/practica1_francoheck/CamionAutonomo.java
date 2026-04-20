package com.mycompany.practica1_francoheck;
/**
 * Camión autónomo - Es un vehículo.
 * @author Franco Heck
 */
public class CamionAutonomo extends Vehiculo {
    /**
     * Constructor
     * @param id Identificador único del camión
     */
    public CamionAutonomo(int id) {
        super(id);
    }
    
    /**
     * Define el patrón de movimiento del camión autónomo.
     * El camión se desplaza por rutas terrestres predefinidas.
     */
    @Override
    public void patronMovimiento() {
        System.out.println("Camion " + getId() + " - Movimiento terrestre");
    }
}
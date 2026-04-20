package com.mycompany.practica1_francoheck;
/**
 * Dron de transporte - Es un vehículo y es conectable
 * @author Franco Heck
 */
public class DronTransporte extends Vehiculo implements IConectable { 
    /**
     * Constructor
     * @param id Identificador único del dron
     */
    public DronTransporte(int id) {
        super(id);
    }
    /**
     * Define el patrón de movimiento del dron.
     */
    @Override
    public void patronMovimiento() {
        System.out.println("Dron " + getId() + " - Movimiento aereo");
    }
    /**
     * Sincroniza el GPS del dron con la red satelital.
     */
    @Override
    public void sincronizarGPS() {
        System.out.println("Dron " + getId() + " - GPS sincronizado");
    }
}
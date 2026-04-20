package com.mycompany.practica1_francoheck;
import java.util.ArrayList;

/**
 * Centro de control que gestiona la flota de vehículos
 * @author Franco Heck
 */
public class CentroControl {
    /** Colección que almacena todos los vehículos registrados */
    private ArrayList<Vehiculo> flota;
    /**
     * Constructor de la clase.
     * Inicializa una nueva lista vacía para almacenar los vehículos.
     */
    public CentroControl() {
        flota = new ArrayList<>();
    }
    /**
     * Registra una nueva unidad en el centro de control.
     * @param v El vehículo a registrar.
     */
    public void registrarUnidad(Vehiculo v) {
        flota.add(v);
    }
    /**
     * Monitorea toda la flota de vehículos registrados.
     * IConectable para ejecutar también la sincronización GPS.
     */
    public void monitorearFlota() {
        for (Vehiculo v : flota) {
            v.patronMovimiento();
            if (v instanceof IConectable) {
                ((IConectable) v).sincronizarGPS();
            }
        }
    }
}
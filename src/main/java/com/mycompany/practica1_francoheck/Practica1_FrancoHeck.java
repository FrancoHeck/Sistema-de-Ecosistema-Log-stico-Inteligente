package com.mycompany.practica1_francoheck;
/**
 *
 * @author franc
 */
public class Practica1_FrancoHeck {

    public static void main(String[] args) {
        CentroControl centro = new CentroControl();
        
        DronTransporte dron1 = new DronTransporte(1);
        DronTransporte dron2 = new DronTransporte(2);
        CamionAutonomo camion1 = new CamionAutonomo(1);
        CamionAutonomo camion2 = new CamionAutonomo(2);
        
        centro.registrarUnidad(dron1);
        centro.registrarUnidad(camion1);
        centro.registrarUnidad(dron2);
        centro.registrarUnidad(camion2);
        
        centro.monitorearFlota();
    }
}
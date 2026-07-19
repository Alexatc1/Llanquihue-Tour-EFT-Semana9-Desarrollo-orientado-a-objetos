package service;

import java.util.ArrayList;
import model.PaqueteTuristico;

/**
 * Clase representa los servicios a los que el usuario puede acceder.
 * Clase utilizada para interactuar con la arraylist de paquetes turisticos.
 */

public class Servicios {
    private ArrayList<PaqueteTuristico> paquetes;   
    
/**
 * 
 * @param paquetes representa el nombre de la Arraylist 
 */
    public Servicios(ArrayList<PaqueteTuristico> paquetes) {
        this.paquetes = paquetes;
    }
    
    /**
     * Metodo para listar los contenidos de la ArrayList
     */
    
    public void listarPaquetes() {
        if (paquetes.isEmpty()) {
            System.out.println("No hay paquetes cargados.");
        } else {
            for (PaqueteTuristico paqueteturistico : paquetes) {
                System.out.println(paqueteturistico);
            }
        }
    }
}

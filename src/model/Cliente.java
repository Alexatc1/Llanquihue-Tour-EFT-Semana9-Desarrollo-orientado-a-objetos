package model;

/**
 * Clase que representa un cliente de Llanquihue Tour
 * Hereda de Persona e implementa la interfaz Registrable
 */
public class Cliente extends Persona implements Registrable{
    
    private String numPersonas;

    public Cliente(String numPersonas, String nombre, String rut) {
        super(nombre, rut);
        this.numPersonas = numPersonas;
    }

    public String getNumPersonas() {
        return numPersonas;
    }

    public void setNumPersonas(String numPersonas) {
        this.numPersonas = numPersonas;
    }

    //Metodos de interface
    
    /**
     * Metodo para registrar un cliente, retorna un mensaje de
     * que se ha registrado de manera correcta
     */
    @Override
    public String registrar() {
        return "Se ha registrado correctamente el Cliente";
    }

    /**
     * Metodo que muestra la informacion del cliente mas a detalle
     * retorna un mensaje mas detallado con la informacion del guia turistico
     */
    @Override
    public String mostrarResumen() {
        return super.mostrarDatosBasicos() +  "el numero de personas es de: " + numPersonas + "\n";
    }
    
    /**
     * Metodo que muestra la informacion basica y resumida de un cliente
     * 
     */
    @Override
    public String mostrarDatosBasicos(){
        return super.mostrarDatosBasicos() +  "Numero de Personas: " + numPersonas + "\n";
    }
    
}

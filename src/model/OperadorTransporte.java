package model;

/**
 * Clase que representa un Operador de transportes de Llanquihue Tour
 * Hereda de Persona e implementa la interfaz Registrable
 */
public class OperadorTransporte extends Persona implements Registrable{
    
    private String patente;

    //Constructor
    public OperadorTransporte(String patente, String nombre, String rut) {
        super(nombre, rut);
        this.patente = patente;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }
    
    

    //Metodos de interface
    
    /**
     * Metodo para registrar un Operador de transportes, retorna un mensaje de
     * que se ha registrado de manera correcta
     */
    @Override
    public String registrar() {
        return "Se ha registrado correctamente el Operador de transportes";
    }

    /**
     * Metodo que muestra la informacion del Operador de transportes mas a detalle
     * retorna un mensaje mas detallado con la informacion del Opereador de transportes
     */
    @Override
    public String mostrarResumen() {
        return super.mostrarDatosBasicos() +  "La placa patente del vehiculo del Operador de transportes es: " + patente + "\n";
    }
    
    /**
     * Metodo que muestra la informacion basica y resumida de un operador de transportes
     * 
     */
    @Override
    public String mostrarDatosBasicos(){
        return super.mostrarDatosBasicos() +  "Placa patente del vehiculo: " + patente + "\n";
    }  
    
}

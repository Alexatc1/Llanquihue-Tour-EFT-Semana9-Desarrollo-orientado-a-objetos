package model;

/**
 * Clase que representa un Proveedor de Llanquihue Tour
 * Hereda de Persona e implementa la interfaz Registrable
 */
public class Proveedor extends Persona implements Registrable{
    
    private String servicio;

    //Constructor
    public Proveedor(String servicio, String nombre, String rut) {
        super(nombre, rut);
        this.servicio = servicio;
    }

    //Getters y setters
    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    //Metodos de interface
    
    /**
     * Metodo para registrar un Proveedor, retorna un mensaje de
     * que se ha registrado de manera correcta
     */
    @Override
    public String registrar() {
        return "Se ha registrado correctamente el Proveedor";
    }

    /**
     * Metodo que muestra la informacion del Proveedor mas a detalle
     * retorna un mensaje mas detallado con la informacion del Proveedor
     */
    @Override
    public String mostrarResumen() {
        return super.mostrarDatosBasicos() +  "el area de servicio del proveedor es: " + servicio + "\n";
    }
    
    /**
     * Metodo que muestra la informacion basica y resumida de un Proveedor
     * 
     */
    @Override
    public String mostrarDatosBasicos(){
        return super.mostrarDatosBasicos() +  "Area del proveedor: " + servicio + "\n";
    }  
    
}

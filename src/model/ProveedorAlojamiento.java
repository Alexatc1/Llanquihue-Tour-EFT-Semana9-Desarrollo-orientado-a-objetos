package model;

/**
 * Clase que representa un Proveedor de alojamientos de Llanquihue Tour
 * Hereda de Persona e implementa la interfaz Registrable
 */
public class ProveedorAlojamiento extends Persona implements Registrable{
    
    private String direccion;

    //Constructor
    public ProveedorAlojamiento(String direccion, String nombre, String rut) {
        super(nombre, rut);
        this.direccion = direccion;
    }

    //Getters y Setters
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    //Metodos de interface
    
    /**
     * Metodo para registrar un Proveedor de alojamientos, retorna un mensaje de
     * que se ha registrado de manera correcta
     */
    @Override
    public String registrar() {
        return "Se ha registrado correctamente el Proveedor de alojamientos";
    }

    /**
     * Metodo que muestra la informacion del Proveedor de alojamientos mas a detalle
     * retorna un mensaje mas detallado con la informacion del Proveedor de alojamientos
     */
    @Override
    public String mostrarResumen() {
        return super.mostrarDatosBasicos() +  "la direccion del alojamiento es: " + direccion + "\n";
    }
    
    /**
     * Metodo que muestra la informacion basica y resumida de un Proveedor de alojamientos
     * 
     */
    @Override
    public String mostrarDatosBasicos(){
        return super.mostrarDatosBasicos() +  "Direccion de alojamiento: " + direccion + "\n";
    }  
}

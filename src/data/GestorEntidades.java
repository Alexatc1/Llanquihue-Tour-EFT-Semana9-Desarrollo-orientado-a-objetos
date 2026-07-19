package data;

import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Guia;
import model.OperadorTransporte;
import model.Proveedor;
import model.ProveedorAlojamiento;
import model.Registrable;

/**
 Gestiona (guarda y muestra) todas las entidades del sistema Llanquihue Tour.
 *
 * Clase es una lista para almacenar las distintas entidades registrables dentro de 
 * Llanquihue Tour como guias turisticos, Proveedores y clientes, etc.
 * 
 */
public class GestorEntidades {
    
    /** Lista donde se guardan todasa las entidades registrables. 
     * 
     */
    private List<Registrable> listaEntidades;
    
    /**
     * Constructor.
     */   
    public GestorEntidades() {
        listaEntidades = new ArrayList<>();
    }
    
    
    /**
     * Agrega una entidad a la lista.
     *
     * El parámetro es de tipo Registrable, por lo que acepta cualquier
     * objeto que herede de ella.
     *
     * @param entidad es la entidad que se quiera agregar a la lista
     */
    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }
    
    /**
     * Construye un texto con el resumen de todas las entidades registrados.
     *
     * Recorre la lista con un bucle for-each. Para cada entidad usa el
     * operador instanceof.
     *
     * @return un texto con los datos de todos las entidades, o un mensaje indicando
     *         que no hay entidades si la lista está vacía
     */
    public String obtenerResumenEntidades() {

        if (listaEntidades.isEmpty()) {
            return "No hay entidades registrados.";
        }

        String resumen = "";

        for (Registrable entidad : listaEntidades) {

            if (entidad instanceof Guia) {

                Guia guiaturistico = (Guia) entidad;

                resumen += "Tipo detectado correctamente, esta es una instancia de un: Guia Turistico.\n";
                resumen += guiaturistico.mostrarDatosBasicos();

            } else if (entidad instanceof OperadorTransporte) {

                OperadorTransporte operadortransporte = (OperadorTransporte) entidad;

                resumen += "Tipo detectado correctamente, esta es una instancia de un: Operador de transportes.\n";
                resumen += operadortransporte.mostrarDatosBasicos();

            } else if (entidad instanceof Cliente) {

                Cliente cliente = (Cliente) entidad;

                resumen += "Tipo detectado correctamente, esta es una instancia de un: Cliente.\n";
                resumen += cliente.mostrarResumen();
                
            } else if (entidad instanceof ProveedorAlojamiento) {

                ProveedorAlojamiento proveedoralojamiento = (ProveedorAlojamiento) entidad;

                resumen += "Tipo detectado correctamente, esta es una instancia de un: Proveedor de alojamientos.\n";
                resumen += proveedoralojamiento.mostrarResumen();
                
            } else if (entidad instanceof Proveedor) {
                
                Proveedor proveedor = (Proveedor) entidad;
                
                resumen += "Tipo detectado correctamente, esta es una instancia de un: Proveedor.\n";
                resumen += proveedor.mostrarResumen();
            }
            

            resumen += "========================\n";
        }

        return resumen;
    }
    
}

package data;

import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.PaqueteTuristico;
import model.Registrable;

/**
 *
 * @author Admin
 */
public class GestorReservas {
 /** Lista donde se guardan todasa las reservas registradas. 
     * 
     */
    private List<Registrable> listaReservas;
    
    /**
     * Constructor.
     */   
    public GestorReservas() {
        listaReservas = new ArrayList<>();
    }
    
    
    /**
     * Agrega una reserva a la lista.
     *
     * El parámetro es de tipo Registrable, por lo que acepta cualquier
     * objeto que herede de ella.
     *
     * @param reserva es la reserva que se quiera agregar a la lista
     */
    public void agregarReserva(Registrable reserva) {
        listaReservas.add(reserva);
    }
    
    /**
     * Construye un texto con el resumen de todos los paquetes turisticos registrados.
     *
     * Recorre la lista con un bucle for-each. Para cada entidad usa el
     * operador instanceof.
     *
     * @return un texto con los datos de todos las entidades, o un mensaje indicando
     *         que no hay entidades si la lista está vacía
     */
    public String obtenerResumenReservas() {

        if (listaReservas.isEmpty()) {
            return "No hay reservas registradas.";
        }

        String resumen = "";

        for (Registrable reserva : listaReservas) {

            if (reserva instanceof Cliente) {

                Cliente cliente = (Cliente) reserva;

                resumen += "Reserva registrada exitosamente.\n";
                resumen += cliente.mostrarDatosBasicos();

            } else if (reserva instanceof PaqueteTuristico) {

                PaqueteTuristico paqueteturistico = (PaqueteTuristico) reserva;

                resumen += "Paquete Turistico seleccionado es: ";
                resumen += paqueteturistico.mostrarResumen();
            }
            

            
        }

        return resumen;
    }
    
}

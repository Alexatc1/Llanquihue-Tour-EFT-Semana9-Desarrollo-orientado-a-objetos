package model;

/**
 * Esta clase se utiliza para la creacion de un paquete turistico.
 * Representa un paquete turistico.
 */

public class PaqueteTuristico implements Registrable{
    private String codigo;
    private String nombre;
    private String categoria;
    private String valor;

    /**
     * 
     * @param codigo representa el codigo del paquete turistico
     * @param nombre representa el nombre del paquete turistico
     * @param categoria representa la categoria a la que pertenece
     * @param valor representa el valor del paquete turistico
     */
    public PaqueteTuristico(String codigo, String nombre, String categoria, String valor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.valor = valor;
    }
    
    //getters y setters

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    /**
     * Metodo toString
     * @return devuelve la informacion completa del paquete turistico
     * en formato de texto utilizando el metodo toString
     */
    @Override
    public String toString() {
        return "PaqueteTuristico{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precio=$" + valor +
                '}';
    }

    @Override
    public String registrar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String mostrarResumen() {
        return "{" + "Codigo: " + codigo + "," + " Nombre: " + nombre + "," + " Categoria: " + categoria + "," + " Precio: " + valor + " } \n=================\n";
    }
            
}

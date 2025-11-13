
package ec.edu.espoch.bibliotecacentral;

public class Ejemplar {
    public String codigo;
    public EstadoEjemplar estado;

    public Ejemplar(String codigo, EstadoEjemplar estado) {
        this.codigo = codigo;
        this.estado = estado;
    }
    
    public void cambiarEstado(EstadoEjemplar nuevoEstado){
        this.estado=nuevoEstado;
    }
    
    
    
}

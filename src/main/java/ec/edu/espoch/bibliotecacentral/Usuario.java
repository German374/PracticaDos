
package ec.edu.espoch.bibliotecacentral;

public class Usuario {
    public String idUsuario;
    public String nombre;
    public TipoUsuario tipo;

    public Usuario(String idUsuario, String nombre, TipoUsuario tipo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    
    
    public void solicitarPrestamo(EstadoEjemplar ejemplar){
        
    }
    public boolean comprobarDisponibilidad(){
        return false;
    }
}

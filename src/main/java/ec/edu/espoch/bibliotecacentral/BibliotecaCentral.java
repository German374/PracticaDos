
package ec.edu.espoch.bibliotecacentral;

public class BibliotecaCentral {

    public static void main(String[] args) {
        Usuario usuarioUno = new Usuario("1", "Elena", TipoUsuario.ESTUDIANTE);
        usuarioUno.comprobarDisponibilidad();
        Obra obraUno = new Obra("Odisea", "Franco", "1");
        System.out.println(usuarioUno.toString());
        System.out.println(obraUno.toString());
    }
}

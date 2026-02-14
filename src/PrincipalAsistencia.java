import interaccion.Consola;
import servicios.GestionEstudiantes;

import java.util.Date;

public class PrincipalAsistencia {
    public static void main(String[] blue){
        System.out.println("Iniciando programa");
        // leer datos
        Consola consola = new Consola();
        long codigo = consola.leerNumero("Digite su código");
        String nombre = consola.leerCadena("Digite su nombre");
        String apellido = consola.leerCadena("Digite su apellido");
        Date fecha = consola.leerFecha("Digite su fecha de asistencia (dd/MM/yyyy)");

        /*System.out.println(codigo);
        System.out.println(nombre);
        System.out.println(apellido);
        System.out.println(fecha);*/

        GestionEstudiantes gestion = new GestionEstudiantes();
        gestion.adicionar(codigo,nombre,apellido);

        gestion.imprimirListaGeneral();

        System.out.println("Finalizando programa");

    }
}

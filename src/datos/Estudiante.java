package datos;

import java.util.ArrayList;

public class Estudiante {
    public long codigo;
    public String nombre;
    public String apellido;
    public ArrayList<Asistencia> asistencias = new ArrayList<>();

    @Override
    public String toString() {
        String info = "Estudiante { "+codigo+ " nombre "+nombre+" "+apellido+" }\n";
        for(Asistencia asistencia: asistencias){
            info += asistencia;
        }
        return info;
    }
    public void adicionarAsistencia(Asistencia asistencia){
        asistencias.add(asistencia);

    }
}

package datos;

public class Estudiante {
    public long codigo;
    public String nombre;
    public String apellido;
    public Asistencia[] asistencias;

    @Override
    public String toString() {
        return "El estudiante código "+codigo+ "se llama "+nombre+" "+apellido;
    }
}

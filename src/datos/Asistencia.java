package datos;


import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Asistencia {
    public LocalDate fecha;
    public boolean asistio;
    @Override
    public String toString() {

        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " Asistió \n" ;
    }
}

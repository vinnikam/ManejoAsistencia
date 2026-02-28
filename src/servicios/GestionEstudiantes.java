package servicios;

import datos.Asistencia;
import datos.Estudiante;

import javax.swing.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class GestionEstudiantes {
    private ArrayList<Estudiante> estudiantes;
    private List<LocalDate> sabados ;
    //constructor
    public GestionEstudiantes(){
        this.estudiantes = new ArrayList<>();
        this.sabados = new ArrayList<>();
    }
    public void adicionar(long nose, String cualquiera, String apellido){
        // crea instancia de Estudiante
        Estudiante elestud = new Estudiante();
        // Adiciono los datos de entrada a los atributos
        elestud.codigo = nose;
        elestud.nombre = cualquiera;
        elestud.apellido = apellido;
        // adiciono la instancia creada con datos a la lista.
        this.estudiantes.add(elestud);
    }
    public void adicionarRegistrar(long nose, String cualquiera, String apellido, LocalDate fecha){
        Estudiante estudiante = estudiantes.stream()
                .filter(e -> e.codigo == nose)
                .findFirst()
                .orElse(null);

        if (estudiante == null) {
            Estudiante elestud = new Estudiante();
            // Adiciono los datos de entrada a los atributos
            elestud.codigo = nose;
            elestud.nombre = cualquiera;
            elestud.apellido = apellido;
            // adiciono la instancia creada con datos a la lista.
            this.estudiantes.add(elestud);

        }
        this.agregarAsistencia(nose, fecha);
        // crea instancia de Estudiante


    }
    public void adicionarAsistencia(long codigo, LocalDate fecha){
        Asistencia asistencia = new Asistencia();
        asistencia.asistio = true;
        asistencia.fecha = fecha;

        for(Estudiante ele : this.estudiantes){
            if(ele.codigo == codigo){
                ele.asistencias.add(asistencia);
                System.out.println("Inscribio");
            }
        }
    }
    public void imprimirListaGeneral(){
        System.out.println(" LISTA GENERAL ");
        System.out.println(" - - -- - - -- - - - ");
        System.out.println(" codigo   |  nombre  | apellido   ");

        for (Estudiante estudiante: estudiantes){
            System.out.println(estudiante.codigo+ "  | "+ estudiante.nombre +" | "+ estudiante.apellido);
        }
    }
    public void imprimirListaAsistencia(){
        System.out.println(" LISTA GENERAL ");
        System.out.println(" - - -- - - -- - - - ");
        System.out.println(" codigo   |  nombre  | apellido | total  ");


        for (Estudiante estudiante: estudiantes){
            int conteo = 0;
            int total = estudiante.asistencias.size();
            for (Asistencia asistencia: estudiante.asistencias){
                if (asistencia.asistio == true){
                    conteo ++;
                }
            }
            System.out.println(estudiante.codigo+ "  | "+ estudiante.nombre +" | "+ estudiante.apellido + " | "+ estudiante.asistencias.size()+"/"+sabados.size());

        }
    }
    public void imprimirEstudiante(long codigo){
        Optional<Estudiante> elEstudiante = estudiantes.stream()
                .filter(p -> p.codigo == codigo)
                .findFirst();
        if (elEstudiante.isPresent())
            System.out.println(elEstudiante.get());
        else
            System.out.println("No existe");
    }
    public void cargarFechas(){
         // Empezamos en febrero de 2026
        LocalDate inicio = LocalDate.of(2026, Month.FEBRUARY, 1)
                .with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));

        // Finalizamos al terminar mayo de 2026
        LocalDate fin = LocalDate.of(2026, Month.MAY, 31);

        // Iterar sumando 7 días
        LocalDate fechaActual = inicio;
        while (!fechaActual.isAfter(fin)) {
            sabados.add(fechaActual);
            fechaActual = fechaActual.plusWeeks(1);
        }

    }
    private void agregarAsistencia(long codigoBuscado, LocalDate fechaSeleccionada){
        Estudiante estudiante = estudiantes.stream()
                .filter(e -> e.codigo == codigoBuscado)
                .findFirst()
                .orElse(null);

        if (estudiante == null) {
            JOptionPane.showMessageDialog(null, "Error: Código de estudiante no encontrado.");
            return;
        }
        boolean yaTieneAsistencia = estudiante.asistencias.stream()
                .anyMatch(a -> a.fecha.equals(fechaSeleccionada));

        if (yaTieneAsistencia) {
            JOptionPane.showMessageDialog(null, "El estudiante ya tiene una asistencia registrada para el " +
                    fechaSeleccionada.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        } else {
            Asistencia asistencia = new Asistencia();
            asistencia.fecha = fechaSeleccionada;
            asistencia.asistio = true;
            estudiante.adicionarAsistencia(asistencia);
            JOptionPane.showMessageDialog(null, "Asistencia registrada con éxito para: " + estudiante.nombre);
        }
    }
}

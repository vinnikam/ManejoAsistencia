package interaccion;

import dev.vinni.util.UtilArchivos;
import servicios.GestionEstudiantes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Vector;

public class Ventana extends JFrame {
    // componentes gráficos
    private JButton btBuscaCodigo;
    private JButton btGuarda;
    private JLabel jLabel1;
    private JLabel lblCodigo;
    private JTextField codigoTxt;
    private JLabel lblNombre;
    private JTextField nombreTxt;
    private JLabel lblApellido;
    private JTextField apellidoTxt;
    private JLabel lblListado;
    private JComboBox<LocalDate> comboFechas;
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private GestionEstudiantes gestionEstudiantes = new GestionEstudiantes();

    public Ventana() {
        gestionEstudiantes.cargarFechas();
        this.setTitle("Ventana");
        this.iniciarComponentes();
    }
    private void iniciarComponentes() {

        this.setTitle("Cliente ");
        jLabel1 = new JLabel();

        codigoTxt = new JTextField();
        lblCodigo = new JLabel();
        nombreTxt = new JTextField();
        lblNombre = new JLabel();

        apellidoTxt = new JTextField();
        lblApellido = new JLabel();

        lblListado = new JLabel();

        btGuarda = new JButton();
        btBuscaCodigo = new JButton();


        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 0));
        jLabel1.setText("Registro de asistencia ");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(110, 10, 250, 17);
        // Etiqueta codigo
        lblCodigo.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        lblCodigo.setText("Código :");
        getContentPane().add(lblCodigo);
        lblCodigo.setBounds(20, 50, 80, 30);
        // Caja del Código
        codigoTxt.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        getContentPane().add(codigoTxt);
        codigoTxt.setBounds(40, 80, 150, 30);
        // Etiqueta nombre
        lblNombre.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        lblNombre.setText("Nombre :");
        getContentPane().add(lblNombre);
        lblNombre.setBounds(20, 120, 120, 30);
        // Caja del nombre
        nombreTxt.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        getContentPane().add(nombreTxt);
        nombreTxt.setBounds(40, 150, 250, 30);
        // Etiqueta apellido
        lblApellido.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        lblApellido.setText("Apellido :");
        getContentPane().add(lblApellido);
        lblApellido.setBounds(20, 190, 120, 30);
        // Caja del nombre
        apellidoTxt.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        getContentPane().add(apellidoTxt);
        apellidoTxt.setBounds(40, 220, 250, 30);

        // Etiqueta apellido
        lblListado.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        lblListado.setText("Fecha de asistencia :");
        lblListado.setBounds(250, 50, 200, 30);
        getContentPane().add(lblListado);

        comboFechas = new JComboBox<>(generarSabados());
        comboFechas.setBounds(250, 80, 200, 30);
        comboFechas.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N

        comboFechas.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof LocalDate) {
                    setText(((LocalDate) value).format(formato));
                }
                return this;
            }
        });
        getContentPane().add(comboFechas);

        btGuarda.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        btGuarda.setBounds(100, 280, 120, 27);
        btGuarda.setText("Guardar");
        btGuarda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btGuardaActionPerformed(evt);
            }
        });
        getContentPane().add(btGuarda);

        btBuscaCodigo.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        btBuscaCodigo.setBounds(250, 280, 200, 27);
        btBuscaCodigo.setText("Buscar X Código");
        btBuscaCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btBuscaCodigoActionPerformed(evt);
            }
        });
        getContentPane().add(btBuscaCodigo);


        setSize(new java.awt.Dimension(491, 375));
        setLocationRelativeTo(null);
    }

    private void btGuardaActionPerformed(ActionEvent evt) {
        this.guardar();
    }
    private void btBuscaCodigoActionPerformed(ActionEvent evt) {
        this.buscarXCodigo();
    }

    private void guardar() {
        String nombre = this.nombreTxt.getText();
        String apellido = this.apellidoTxt.getText();
        String codigo = this.codigoTxt.getText();
        LocalDate fechaSel = (LocalDate) comboFechas.getSelectedItem();
        gestionEstudiantes.adicionarRegistrar(Long.parseLong(codigo), nombre, apellido, fechaSel);
        ArrayList<String> datos = new ArrayList<>();
        UtilArchivos.guardar("archivo.txt",datos, true);
        gestionEstudiantes.imprimirListaAsistencia();
        gestionEstudiantes.imprimirListaGeneral();



    }
    private void buscarXCodigo(){
        String codigo = this.codigoTxt.getText();
        gestionEstudiantes.imprimirEstudiante(Long.parseLong(codigo));
    }
    private Vector<LocalDate> generarSabados() {
        Vector<LocalDate> fechas = new Vector<>();
        LocalDate fecha = LocalDate.of(2026, 2, 1).with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
        LocalDate fin = LocalDate.of(2026, 5, 31);
        while (!fecha.isAfter(fin)) {
            fechas.add(fecha);
            fecha = fecha.plusWeeks(1);
        }
        return fechas;
    }
}
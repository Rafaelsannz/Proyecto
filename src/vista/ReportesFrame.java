package vista;
import controlador.ReportesGerenciales;
import javax.swing.*; import javax.swing.table.DefaultTableModel; import java.time.LocalDate;
public class ReportesFrame extends JFrame {
    private ReportesGerenciales reportes;
    private DefaultTableModel modOcupacion, modProductividad, modTopJugadores, modIngresos;

    public ReportesFrame(ReportesGerenciales reportes) {
        this.reportes=reportes;
        initComponents();
        aplicarEstilo();
        setSize(1220, 620);
        setLocationRelativeTo(null);
        String hoy=LocalDate.now().toString(); String inicio=LocalDate.now().withDayOfMonth(1).toString(); txtOcuIni.setText(inicio); txtOcuFin.setText(hoy); txtOcuDias.setEditable(false); txtOcuDias.setToolTipText("Se calcula automáticamente a partir de las fechas"); txtIngIni.setText(inicio); txtIngFin.setText(hoy);
        modOcupacion = new DefaultTableModel(new String[]{"Código","Nombre","Tipo","Horas Reservadas","% Ocupación"},0); tablaOcupacion.setModel(modOcupacion);
        modProductividad = new DefaultTableModel(new String[]{"DNI","Nombre Completo","Rol","Reservas Registradas","Partidos Supervisados"},0); tablaProductividad.setModel(modProductividad);
        modTopJugadores = new DefaultTableModel(new String[]{"Puesto","DNI","Nombre Completo","Categoría","Reservas Finalizadas"},0); tablaTopJugadores.setModel(modTopJugadores);
        modIngresos = new DefaultTableModel(new String[]{"Concepto de Ingreso","Monto Acumulado"},0); tablaIngresos.setModel(modIngresos);
        cargarTodosLosReportes();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblOcuIni = new javax.swing.JLabel();
        txtOcuIni = new javax.swing.JTextField();
        lblOcuFin = new javax.swing.JLabel();
        txtOcuFin = new javax.swing.JTextField();
        lblOcuDias = new javax.swing.JLabel();
        txtOcuDias = new javax.swing.JTextField();
        btnGenerarOcupacion = new javax.swing.JButton();
        lblIngIni = new javax.swing.JLabel();
        txtIngIni = new javax.swing.JTextField();
        lblIngFin = new javax.swing.JLabel();
        txtIngFin = new javax.swing.JTextField();
        btnCalcularIngresos = new javax.swing.JButton();
        lblOcupacion = new javax.swing.JLabel();
        lblProductividad = new javax.swing.JLabel();
        spOcupacion = new javax.swing.JScrollPane();
        tablaOcupacion = new javax.swing.JTable();
        spProductividad = new javax.swing.JScrollPane();
        tablaProductividad = new javax.swing.JTable();
        lblTop = new javax.swing.JLabel();
        lblIngresos = new javax.swing.JLabel();
        spTop = new javax.swing.JScrollPane();
        tablaTopJugadores = new javax.swing.JTable();
        spIngresos = new javax.swing.JScrollPane();
        tablaIngresos = new javax.swing.JTable();
        btnActualizarTodo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reportes Gerenciales (RF08)");

        lblTitulo.setText("REPORTES GERENCIALES");

        lblOcuIni.setText("Ocupación desde:");

        lblOcuFin.setText("hasta:");

        lblOcuDias.setText("Días del rango:");

        btnGenerarOcupacion.setText("Generar ocupación");
        btnGenerarOcupacion.addActionListener(this::btnGenerarOcupacionActionPerformed);

        lblIngIni.setText("Ingresos desde:");

        lblIngFin.setText("hasta:");

        btnCalcularIngresos.setText("Calcular ingresos");
        btnCalcularIngresos.addActionListener(this::btnCalcularIngresosActionPerformed);

        lblOcupacion.setText("Ocupación por cancha");

        lblProductividad.setText("Productividad del personal");

        tablaOcupacion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spOcupacion.setViewportView(tablaOcupacion);

        tablaProductividad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spProductividad.setViewportView(tablaProductividad);

        lblTop.setText("Top de jugadores");

        lblIngresos.setText("Ingresos desglosados");

        tablaTopJugadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spTop.setViewportView(tablaTopJugadores);

        tablaIngresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spIngresos.setViewportView(tablaIngresos);

        btnActualizarTodo.setText("Actualizar todos los reportes");
        btnActualizarTodo.addActionListener(this::btnActualizarTodoActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblOcuIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtOcuIni, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(lblOcuFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtOcuFin, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(lblOcuDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtOcuDias, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14)
                        .addComponent(btnGenerarOcupacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblIngIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtIngIni, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(lblIngFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtIngFin, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14)
                        .addComponent(btnCalcularIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblOcupacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spOcupacion, javax.swing.GroupLayout.PREFERRED_SIZE, 570, Short.MAX_VALUE)
                            .addComponent(lblTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spTop, javax.swing.GroupLayout.PREFERRED_SIZE, 570, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProductividad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spProductividad, javax.swing.GroupLayout.PREFERRED_SIZE, 570, Short.MAX_VALUE)
                            .addComponent(lblIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 570, Short.MAX_VALUE)))
                    .addComponent(btnActualizarTodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOcuIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtOcuIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOcuFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtOcuFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOcuDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtOcuDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGenerarOcupacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIngIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIngIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIngFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIngFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCalcularIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOcupacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblProductividad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spOcupacion, javax.swing.GroupLayout.PREFERRED_SIZE, 140, Short.MAX_VALUE)
                    .addComponent(spProductividad, javax.swing.GroupLayout.PREFERRED_SIZE, 140, Short.MAX_VALUE))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spTop, javax.swing.GroupLayout.PREFERRED_SIZE, 140, Short.MAX_VALUE)
                    .addComponent(spIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 140, Short.MAX_VALUE))
                .addGap(14, 14, 14)
                .addComponent(btnActualizarTodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void aplicarEstilo() {
        tablaOcupacion.setRowHeight(20);
        tablaOcupacion.setAutoCreateRowSorter(true);
        tablaOcupacion.getTableHeader().setReorderingAllowed(false);
        tablaProductividad.setRowHeight(20);
        tablaProductividad.setAutoCreateRowSorter(true);
        tablaProductividad.getTableHeader().setReorderingAllowed(false);
        tablaTopJugadores.setRowHeight(20);
        tablaTopJugadores.setAutoCreateRowSorter(true);
        tablaTopJugadores.getTableHeader().setReorderingAllowed(false);
        tablaIngresos.setRowHeight(20);
        tablaIngresos.setAutoCreateRowSorter(true);
        tablaIngresos.getTableHeader().setReorderingAllowed(false);
    }

    private void btnGenerarOcupacionActionPerformed(java.awt.event.ActionEvent evt) {
        cargarOcupacion();
    }

    private void btnCalcularIngresosActionPerformed(java.awt.event.ActionEvent evt) {
        cargarIngresos();
    }

    private void btnActualizarTodoActionPerformed(java.awt.event.ActionEvent evt) {
        cargarTodosLosReportes();
    }

    private void cargarTodosLosReportes() {
        cargarOcupacion();
        cargarProductividad();
        cargarTopJugadores();
        cargarIngresos();
    }

    private void cargarOcupacion() {
        LocalDate ini = leerFecha(txtOcuIni), fin = leerFecha(txtOcuFin);
        if (ini == null || fin == null) return;
        if (fin.isBefore(ini)) {
            JOptionPane.showMessageDialog(this, "La fecha final no puede ser anterior a la inicial.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int dias = (int) java.time.temporal.ChronoUnit.DAYS.between(ini, fin) + 1;   // ambos días incluidos
        txtOcuDias.setText(String.valueOf(dias));
        llenarModelo(modOcupacion, reportes.obtenerDatosOcupacion(ini.toString(), fin.toString(), dias));
    }

    private LocalDate leerFecha(JTextField campo) {
        try {
            return LocalDate.parse(campo.getText().trim());
        } catch (java.time.format.DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese fechas válidas con formato AAAA-MM-DD.", "Validación", JOptionPane.WARNING_MESSAGE);
            campo.requestFocus();
            return null;
        }
    }

    private void cargarProductividad() {
        llenarModelo(modProductividad, reportes.obtenerDatosProductividad());
    }

    private void cargarTopJugadores() {
        llenarModelo(modTopJugadores, reportes.obtenerDatosTopJugadores());
    }

    private void cargarIngresos() {
        LocalDate ini = leerFecha(txtIngIni), fin = leerFecha(txtIngFin);
        if (ini == null || fin == null) return;
        if (fin.isBefore(ini)) {
            JOptionPane.showMessageDialog(this, "La fecha final no puede ser anterior a la inicial.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        llenarModelo(modIngresos, reportes.obtenerDatosIngresos(ini.toString(), fin.toString()));
    }

    private void llenarModelo(DefaultTableModel modelo, Object[][] datos) {
        modelo.setRowCount(0);
        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarTodo;
    private javax.swing.JButton btnCalcularIngresos;
    private javax.swing.JButton btnGenerarOcupacion;
    private javax.swing.JLabel lblIngFin;
    private javax.swing.JLabel lblIngIni;
    private javax.swing.JLabel lblIngresos;
    private javax.swing.JLabel lblOcuDias;
    private javax.swing.JLabel lblOcuFin;
    private javax.swing.JLabel lblOcuIni;
    private javax.swing.JLabel lblOcupacion;
    private javax.swing.JLabel lblProductividad;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTop;
    private javax.swing.JScrollPane spIngresos;
    private javax.swing.JScrollPane spOcupacion;
    private javax.swing.JScrollPane spProductividad;
    private javax.swing.JScrollPane spTop;
    private javax.swing.JTable tablaIngresos;
    private javax.swing.JTable tablaOcupacion;
    private javax.swing.JTable tablaProductividad;
    private javax.swing.JTable tablaTopJugadores;
    private javax.swing.JTextField txtIngFin;
    private javax.swing.JTextField txtIngIni;
    private javax.swing.JTextField txtOcuDias;
    private javax.swing.JTextField txtOcuFin;
    private javax.swing.JTextField txtOcuIni;
    // End of variables declaration//GEN-END:variables
}

package vista;
import controlador.*;
import modelo.*;
import javax.swing.*; import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;
public class AgendaReservasFrame extends JFrame {
    private GestionReservas gestionReservas; private GestionCanchas gestionCanchas; private GestionJugadores gestionJugadores; private GestionServicios gestionServicios; private Empleado usuario;
    private DefaultTableModel modeloReservas, modeloAgenda;

    public AgendaReservasFrame(GestionReservas gr, GestionCanchas gc, GestionJugadores gj, GestionServicios gs, Empleado emp) {
        this.gestionReservas=gr;
        this.gestionCanchas=gc;
        this.gestionJugadores=gj;
        this.gestionServicios=gs;
        this.usuario=emp;
        initComponents();
        aplicarEstilo();
        setSize(1200, 620);
        setMinimumSize(new java.awt.Dimension(1000, 580));
        setLocationRelativeTo(null);
        String hoy = LocalDate.now().toString(); txtFecha.setText(hoy); txtFechaAgenda.setText(hoy); txtParticipantes.setText("10");
        for(int h=8; h<=22; h++) cmbHoraInicio.addItem(String.valueOf(h)); cmbDuracion.setModel(new DefaultComboBoxModel<>(new String[]{"1","2","3"}));
        modeloReservas = new DefaultTableModel(new String[]{"N°","Fecha","Horario","Cancha","Titular","Total (S/.)","Adelanto","Incidencias","Estado"},0) { public boolean isCellEditable(int r,int c){return false;} }; tablaReservas.setModel(modeloReservas);
        modeloAgenda = new DefaultTableModel(new String[]{"Franja horaria","Disponibilidad","Reserva N°","Titular","Estado"},0) { public boolean isCellEditable(int r,int c){return false;} }; tablaAgenda.setModel(modeloAgenda);
        boolean recep=usuario.getRol().equalsIgnoreCase("Recepcionista"); boolean campo=usuario.getRol().equalsIgnoreCase("Encargado de Cancha");
        lblJugador.setVisible(recep); cmbJugadores.setVisible(recep); lblCancha.setVisible(recep); cmbCanchas.setVisible(recep); lblFecha.setVisible(recep); txtFecha.setVisible(recep); lblHora.setVisible(recep); cmbHoraInicio.setVisible(recep); lblDuracion.setVisible(recep); cmbDuracion.setVisible(recep); lblParticipantes.setVisible(recep); txtParticipantes.setVisible(recep); btnCrearReserva.setVisible(recep);
        btnAgregarServicio.setVisible(recep); btnAgregarPaquete.setVisible(recep); btnConfirmar.setVisible(recep); btnCancelar.setVisible(recep); btnIniciar.setVisible(campo); btnIncidencia.setVisible(campo); btnFinalizar.setVisible(campo);
        cargarCombos(); cargarTablaReservas("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblJugador = new javax.swing.JLabel();
        cmbJugadores = new javax.swing.JComboBox();
        lblCancha = new javax.swing.JLabel();
        cmbCanchas = new javax.swing.JComboBox();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblHora = new javax.swing.JLabel();
        cmbHoraInicio = new javax.swing.JComboBox();
        lblDuracion = new javax.swing.JLabel();
        cmbDuracion = new javax.swing.JComboBox();
        lblParticipantes = new javax.swing.JLabel();
        txtParticipantes = new javax.swing.JTextField();
        btnCrearReserva = new javax.swing.JButton();
        lblFiltroFecha = new javax.swing.JLabel();
        txtFiltroFecha = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        btnVerTodas = new javax.swing.JButton();
        spReservas = new javax.swing.JScrollPane();
        tablaReservas = new javax.swing.JTable();
        btnAgregarServicio = new javax.swing.JButton();
        btnAgregarPaquete = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnIniciar = new javax.swing.JButton();
        btnIncidencia = new javax.swing.JButton();
        btnFinalizar = new javax.swing.JButton();
        btnHistorial = new javax.swing.JButton();
        lblSecAgenda = new javax.swing.JLabel();
        lblCanchaAgenda = new javax.swing.JLabel();
        cmbCanchaAgenda = new javax.swing.JComboBox();
        lblFechaAgenda = new javax.swing.JLabel();
        txtFechaAgenda = new javax.swing.JTextField();
        btnConsultarAgenda = new javax.swing.JButton();
        spAgenda = new javax.swing.JScrollPane();
        tablaAgenda = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Agenda Diaria y Control de Reservas (RF05, RF06, RF11)");

        lblTitulo.setText("AGENDA Y CONTROL DE RESERVAS");

        lblJugador.setText("Jugador titular:");

        cmbJugadores.addActionListener(this::cmbJugadoresActionPerformed);

        lblCancha.setText("Cancha:");

        cmbCanchas.addActionListener(this::cmbCanchasActionPerformed);

        lblFecha.setText("Fecha (AAAA-MM-DD):");

        lblHora.setText("Hora:");

        cmbHoraInicio.addActionListener(this::cmbHoraInicioActionPerformed);

        lblDuracion.setText("Duración (h):");

        cmbDuracion.addActionListener(this::cmbDuracionActionPerformed);

        lblParticipantes.setText("Participantes:");

        btnCrearReserva.setText("Crear reserva pendiente");
        btnCrearReserva.addActionListener(this::btnCrearReservaActionPerformed);

        lblFiltroFecha.setText("Filtrar fecha:");

        btnFiltrar.setText("Filtrar");
        btnFiltrar.addActionListener(this::btnFiltrarActionPerformed);

        btnVerTodas.setText("Ver todas");
        btnVerTodas.addActionListener(this::btnVerTodasActionPerformed);

        tablaReservas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spReservas.setViewportView(tablaReservas);

        btnAgregarServicio.setText("+ Servicio");
        btnAgregarServicio.addActionListener(this::btnAgregarServicioActionPerformed);

        btnAgregarPaquete.setText("+ Paquete");
        btnAgregarPaquete.addActionListener(this::btnAgregarPaqueteActionPerformed);

        btnConfirmar.setText("Confirmar (50% adelanto)");
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);

        btnCancelar.setText("Cancelar reserva");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        btnIniciar.setText("Iniciar partido");
        btnIniciar.addActionListener(this::btnIniciarActionPerformed);

        btnIncidencia.setText("Registrar incidencia");
        btnIncidencia.addActionListener(this::btnIncidenciaActionPerformed);

        btnFinalizar.setText("Finalizar partido");
        btnFinalizar.addActionListener(this::btnFinalizarActionPerformed);

        btnHistorial.setText("Ver historial");
        btnHistorial.addActionListener(this::btnHistorialActionPerformed);

        lblSecAgenda.setText("AGENDA DIARIA Y DISPONIBILIDAD");

        lblCanchaAgenda.setText("Cancha:");

        cmbCanchaAgenda.addActionListener(this::cmbCanchaAgendaActionPerformed);

        lblFechaAgenda.setText("Fecha:");

        btnConsultarAgenda.setText("Consultar disponibilidad");
        btnConsultarAgenda.addActionListener(this::btnConsultarAgendaActionPerformed);

        tablaAgenda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spAgenda.setViewportView(tablaAgenda);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblJugador)
                        .addGap(8)
                        .addComponent(cmbJugadores, 0, 340, Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(lblCancha)
                        .addGap(8)
                        .addComponent(cmbCanchas, 0, 340, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFecha)
                        .addGap(8)
                        .addComponent(txtFecha, 110, 130, 150)
                        .addGap(14)
                        .addComponent(lblHora)
                        .addGap(8)
                        .addComponent(cmbHoraInicio, 85, 85, 100)
                        .addGap(14)
                        .addComponent(lblDuracion)
                        .addGap(8)
                        .addComponent(cmbDuracion, 65, 70, 80)
                        .addGap(14)
                        .addComponent(lblParticipantes)
                        .addGap(8)
                        .addComponent(txtParticipantes, 55, 60, 70)
                        .addGap(12)
                        .addComponent(btnCrearReserva))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFiltroFecha)
                        .addGap(8)
                        .addComponent(txtFiltroFecha, 120, 300, Short.MAX_VALUE)
                        .addGap(8)
                        .addComponent(btnFiltrar)
                        .addGap(8)
                        .addComponent(btnVerTodas))
                    .addComponent(spReservas, javax.swing.GroupLayout.DEFAULT_SIZE, 1120, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAgregarServicio)
                        .addGap(8)
                        .addComponent(btnAgregarPaquete)
                        .addGap(8)
                        .addComponent(btnConfirmar)
                        .addGap(8)
                        .addComponent(btnCancelar)
                        .addGap(8)
                        .addComponent(btnIniciar)
                        .addGap(8)
                        .addComponent(btnIncidencia)
                        .addGap(8)
                        .addComponent(btnFinalizar)
                        .addGap(8)
                        .addComponent(btnHistorial))
                    .addComponent(lblSecAgenda)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCanchaAgenda)
                        .addGap(8)
                        .addComponent(cmbCanchaAgenda, 0, 350, 400)
                        .addGap(16)
                        .addComponent(lblFechaAgenda)
                        .addGap(8)
                        .addComponent(txtFechaAgenda, 110, 130, 150)
                        .addGap(8)
                        .addComponent(btnConsultarAgenda))
                    .addComponent(spAgenda, javax.swing.GroupLayout.DEFAULT_SIZE, 1120, Short.MAX_VALUE))
                .addGap(20))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(14)
                .addComponent(lblTitulo)
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJugador)
                    .addComponent(cmbJugadores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCancha)
                    .addComponent(cmbCanchas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHora)
                    .addComponent(cmbHoraInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDuracion)
                    .addComponent(cmbDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblParticipantes)
                    .addComponent(txtParticipantes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCrearReserva))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFiltroFecha)
                    .addComponent(txtFiltroFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar)
                    .addComponent(btnVerTodas))
                .addGap(10)
                .addComponent(spReservas, 145, 145, 145)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarServicio)
                    .addComponent(btnAgregarPaquete)
                    .addComponent(btnConfirmar)
                    .addComponent(btnCancelar)
                    .addComponent(btnIniciar)
                    .addComponent(btnIncidencia)
                    .addComponent(btnFinalizar)
                    .addComponent(btnHistorial))
                .addGap(12)
                .addComponent(lblSecAgenda)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCanchaAgenda)
                    .addComponent(cmbCanchaAgenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFechaAgenda)
                    .addComponent(txtFechaAgenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConsultarAgenda))
                .addGap(8)
                .addComponent(spAgenda, 125, 125, 125)
                .addGap(14)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnIncidenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncidenciaActionPerformed
        registrarIncidencia();
    }//GEN-LAST:event_btnIncidenciaActionPerformed

    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarActionPerformed
        finalizarPartido();
    }//GEN-LAST:event_btnFinalizarActionPerformed

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        iniciarPartido();
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void cmbHoraInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHoraInicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbHoraInicioActionPerformed

    private void cmbJugadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJugadoresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbJugadoresActionPerformed

    private void cmbCanchaAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCanchaAgendaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCanchaAgendaActionPerformed

    private void cmbDuracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDuracionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDuracionActionPerformed

    private void cmbCanchasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCanchasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCanchasActionPerformed

    private void aplicarEstilo() {
        tablaReservas.setRowHeight(20);
        tablaReservas.setAutoCreateRowSorter(true);
        tablaReservas.getTableHeader().setReorderingAllowed(false);
        tablaAgenda.setRowHeight(20);
        tablaAgenda.setAutoCreateRowSorter(true);
        tablaAgenda.getTableHeader().setReorderingAllowed(false);
    }

    private void btnCrearReservaActionPerformed(java.awt.event.ActionEvent evt) {
        crearReserva();
    }

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {
        cargarTablaReservas(txtFiltroFecha.getText().trim());
    }

    private void btnVerTodasActionPerformed(java.awt.event.ActionEvent evt) {
        txtFiltroFecha.setText(""); cargarTablaReservas("");
    }

    private void btnAgregarServicioActionPerformed(java.awt.event.ActionEvent evt) {
        agregarServicioAReserva();
    }

    private void btnAgregarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {
        agregarPaqueteAReserva();
    }

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {
        confirmarReserva();
    }

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {
        cancelarReserva();
    }

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {
        verHistorial();
    }

    private void btnConsultarAgendaActionPerformed(java.awt.event.ActionEvent evt) {
        cargarAgendaDiaria();
    }

    private void cargarCombos() {
        if (cmbJugadores != null) {
            cmbJugadores.removeAllItems();
            for (int i = 0; i < gestionJugadores.getCantidad(); i++) {
                Jugador j = gestionJugadores.obtener(i);
                cmbJugadores.addItem(j.getDni() + " - " + j.getNombres() + " " + j.getApellidos() + " (" + j.getTipo() + ")");
            }
        }
        if (cmbCanchas != null) cmbCanchas.removeAllItems();
        cmbCanchaAgenda.removeAllItems();
        for (int i = 0; i < gestionCanchas.getCantidad(); i++) {
            Cancha c = gestionCanchas.obtener(i);
            String item = c.getCodigo() + " - " + c.getNombre() + " [" + c.getTipo() + "]";
            if (cmbCanchas != null) cmbCanchas.addItem(item);
            cmbCanchaAgenda.addItem(item);
        }
    }

    private Reserva obtenerReservaSeleccionada() {
        int fila = tablaReservas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una reserva de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int filaModelo = tablaReservas.convertRowIndexToModel(fila);
        int nro = (int) modeloReservas.getValueAt(filaModelo, 0);
        return gestionReservas.buscarPorNumero(nro);
    }

    private void crearReserva() {
        if (cmbJugadores.getSelectedIndex() == -1 || cmbCanchas.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Debe haber al menos un jugador y una cancha registrados.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String dniJugador = cmbJugadores.getSelectedItem().toString().split(" - ")[0];
        String codCancha = cmbCanchas.getSelectedItem().toString().split(" - ")[0];
        String fecha = txtFecha.getText().trim();

        if (!esFechaValida(fecha)) {
            JOptionPane.showMessageDialog(this, "Ingrese una fecha válida con formato AAAA-MM-DD.", "Validación", JOptionPane.WARNING_MESSAGE);
            txtFecha.requestFocus();
            return;
        }

        int horaInicio = Integer.parseInt(cmbHoraInicio.getSelectedItem().toString());
        int duracion = Integer.parseInt(cmbDuracion.getSelectedItem().toString());

        LocalDateTime inicioReserva = LocalDate.parse(fecha).atTime(horaInicio, 0);
        if (inicioReserva.isBefore(LocalDateTime.now())) {
            JOptionPane.showMessageDialog(this, "Rechazo: no se puede reservar en una fecha u hora que ya pasó.",
                    "Reserva Rechazada", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int cantPart;
        try {
            cantPart = Integer.parseInt(txtParticipantes.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cantidad de participantes debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Jugador titular = gestionJugadores.buscarPorDni(dniJugador);
        Cancha cancha = gestionCanchas.buscarPorCodigo(codCancha);

        // Lista de participantes (RF05): nombres separados por coma. Si se deja vacío, se numeran.
        String[] nombres = null;
        if (cancha != null && cantPart >= 1 && cantPart <= cancha.getCapacidadMax()) {
            String lista = JOptionPane.showInputDialog(this,
                    "Ingrese los nombres de los " + cantPart + " participantes separados por coma\n"
                    + "(deje vacío para registrarlos como Participante 1, 2, ...):",
                    "Participantes", JOptionPane.QUESTION_MESSAGE);
            if (lista == null) return;                       // canceló el diálogo
            if (!lista.trim().isEmpty()) {
                nombres = lista.split(",");
                if (nombres.length != cantPart) {
                    JOptionPane.showMessageDialog(this, "Indicó " + cantPart + " participantes pero escribió " + nombres.length + " nombres.",
                            "Validación", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }
        }

        String error = gestionReservas.registrarReserva(titular, cancha, fecha, horaInicio, duracion, cantPart, usuario);
        if (error.isEmpty()) {
            Reserva creada = gestionReservas.obtenerUltimaReserva();
            for (int i = 0; i < cantPart; i++) {
                String nombre = (nombres != null) ? nombres[i].trim() : "Participante " + (i + 1);
                creada.agregarParticipante(nombre);
            }
            JOptionPane.showMessageDialog(this, "Reserva N° " + creada.getNumeroCorrelativo() + " registrada en estado Pendiente.");
            cargarTablaReservas("");
        } else {
            JOptionPane.showMessageDialog(this, error, "Reserva Rechazada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarServicioAReserva() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (r.estaCerrada()) {
            JOptionPane.showMessageDialog(this, "Una reserva Finalizada o Cancelada no puede modificarse.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gestionServicios.getCantServicios() == 0) {
            JOptionPane.showMessageDialog(this, "No hay servicios adicionales registrados.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] opciones = new String[gestionServicios.getCantServicios()];
        for (int i = 0; i < gestionServicios.getCantServicios(); i++) {
            ServicioAdicional s = gestionServicios.obtenerServicio(i);
            opciones[i] = s.getCodigo() + " - " + s.getNombre() + " (S/. " + s.getPrecioUnitario() + " | Stock: " + s.getStockDisponible() + ")";
        }

        String seleccion = (String) JOptionPane.showInputDialog(this, "Seleccione servicio:",
                "Añadir Servicio", JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (seleccion == null) return;

        String cantStr = JOptionPane.showInputDialog(this, "Ingrese cantidad:", "1");
        if (cantStr == null) return;

        try {
            int cant = Integer.parseInt(cantStr.trim());
            String cod = seleccion.split(" - ")[0];
            ServicioAdicional serv = gestionServicios.buscarServicio(cod);
            if (r.agregarServicio(serv, cant)) {
                JOptionPane.showMessageDialog(this, "Servicio agregado y stock descontado.");
                cargarTablaReservas("");
            } else {
                JOptionPane.showMessageDialog(this, "Stock insuficiente o límite de servicios alcanzado.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarPaqueteAReserva() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (r.estaCerrada()) {
            JOptionPane.showMessageDialog(this, "Una reserva Finalizada o Cancelada no puede modificarse.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gestionServicios.getCantPaquetes() == 0) {
            JOptionPane.showMessageDialog(this, "No hay paquetes promocionales registrados.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] opciones = new String[gestionServicios.getCantPaquetes()];
        for (int i = 0; i < gestionServicios.getCantPaquetes(); i++) {
            PaquetePromocional p = gestionServicios.obtenerPaquete(i);
            opciones[i] = p.getCodigo() + " - " + p.getNombre() + " (S/. " + p.getPrecioPromocional() + ")";
        }

        String seleccion = (String) JOptionPane.showInputDialog(this, "Seleccione paquete promocional:",
                "Añadir Paquete", JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (seleccion == null) return;

        String cod = seleccion.split(" - ")[0];
        PaquetePromocional paq = gestionServicios.buscarPaquete(cod);
        if (r.agregarPaquete(paq)) {
            JOptionPane.showMessageDialog(this, "Paquete promocional agregado.");
            cargarTablaReservas("");
        } else {
            JOptionPane.showMessageDialog(this, "Stock insuficiente en alguno de los servicios del paquete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void confirmarReserva() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (r.registrarAdelanto()) {
            JOptionPane.showMessageDialog(this, String.format("Reserva confirmada. Adelanto 50%%: S/. %.2f", r.getAdelantoPagado()));
            cargarTablaReservas("");
        } else {
            JOptionPane.showMessageDialog(this, "Solo reservas 'Pendiente' pueden confirmarse.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelarReserva() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (r.estaCerrada() || r.getEstado().equals("En Juego")) {
            JOptionPane.showMessageDialog(this, "Solo se pueden cancelar reservas en estado 'Pendiente' o 'Confirmada'.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // Regla de 24 horas (RF06): se calcula con la fecha y hora de la reserva
        LocalDateTime inicio = LocalDate.parse(r.getFecha()).atTime(r.getHoraInicio(), 0);
        long horasAnticipacion = Duration.between(LocalDateTime.now(), inicio).toHours();
        boolean con24h = horasAnticipacion >= 24;

        String detalle = r.getEstado().equals("Confirmada")
                ? (con24h ? "Faltan " + horasAnticipacion + " h: se DEVOLVERÁ el adelanto."
                          : "Faltan menos de 24 h: el adelanto quedará RETENIDO.")
                : "La reserva está Pendiente: no hay adelanto que devolver.";
        int resp = JOptionPane.showConfirmDialog(this,
                "¿Cancelar la reserva N° " + r.getNumeroCorrelativo() + "?\n" + detalle,
                "Cancelar reserva (RF06)", JOptionPane.YES_NO_OPTION);
        if (resp != JOptionPane.YES_OPTION) return;
        if (r.cancelarReserva(con24h)) {
            String msg = (con24h || r.getAdelantoPagado() == 0)
                    ? String.format("Reserva cancelada. Adelanto devuelto: S/. %.2f", r.getAdelantoDevuelto())
                    : String.format("Reserva cancelada (<24h). Adelanto retenido: S/. %.2f", r.getAdelantoPagado());
            JOptionPane.showMessageDialog(this, msg);
            cargarTablaReservas("");
        }
    }

    private void iniciarPartido() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (!r.getEstado().equals("Confirmada")) {
            JOptionPane.showMessageDialog(this, "Solo reservas 'Confirmada' pueden pasar a 'En Juego'.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!r.getCancha().getEstado().equals("Disponible")) {
            JOptionPane.showMessageDialog(this, "No se puede iniciar: la cancha " + r.getCancha().getCodigo()
                    + " está " + r.getCancha().getEstado() + ".", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (r.iniciarPartido()) {
            r.setEncargadoCancha(usuario);
            JOptionPane.showMessageDialog(this, "Partido iniciado. La cancha ahora está Ocupada.");
            cargarTablaReservas("");
        }
    }

    private void registrarIncidencia() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (!r.getEstado().equals("En Juego")) {
            JOptionPane.showMessageDialog(this, "Solo se pueden registrar incidencias en reservas 'En Juego'.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String desc = JOptionPane.showInputDialog(this, "Descripción de la incidencia (ej. Daño de malla, pérdida de balón):");
        if (desc == null || desc.trim().isEmpty()) return;

        String montoStr = JOptionPane.showInputDialog(this, "Monto de cargo por incidencia (S/.):", "0.0");
        if (montoStr == null) return;

        try {
            double monto = Double.parseDouble(montoStr.trim());
            if (!Double.isFinite(monto) || monto < 0) throw new NumberFormatException();
            if (r.agregarIncidencia(new Incidencia(desc.trim(), monto))) {
                JOptionPane.showMessageDialog(this, "Incidencia registrada correctamente.");
                cargarTablaReservas("");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void finalizarPartido() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        if (r.finalizarPartido()) {
            Jugador actualizado = gestionJugadores.registrarCierreReserva(r.getTitular().getDni());
            String msg = "Partido finalizado. Cancha liberada a Disponible.";
            if (actualizado != null) {
                gestionReservas.actualizarTitular(actualizado);
                msg += "\nReservas finalizadas del titular: " + actualizado.getReservasFinalizadas() +
                       " (" + actualizado.getTipo() + ").";
            }
            JOptionPane.showMessageDialog(this, msg);
            cargarCombos();
            cargarTablaReservas("");
        } else {
            JOptionPane.showMessageDialog(this, "Solo reservas 'En Juego' pueden finalizarse.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verHistorial() {
        Reserva r = obtenerReservaSeleccionada();
        if (r == null) return;
        JOptionPane.showMessageDialog(this, r.getHistorialTexto(),
                "Historial de Reserva N° " + r.getNumeroCorrelativo(), JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean esFechaValida(String fecha) {
        try {
            LocalDate.parse(fecha);
            return true;
        } catch (java.time.format.DateTimeParseException ex) {
            return false;
        }
    }

    private void cargarTablaReservas(String filtroFecha) {
        if (!filtroFecha.isEmpty() && !esFechaValida(filtroFecha)) {
            JOptionPane.showMessageDialog(this, "La fecha del filtro debe tener formato AAAA-MM-DD.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        modeloReservas.setRowCount(0);
        for (int i = 0; i < gestionReservas.getCantidad(); i++) {
            Reserva r = gestionReservas.obtener(i);
            if (filtroFecha.isEmpty() || r.getFecha().equals(filtroFecha)) {
                modeloReservas.addRow(new Object[]{
                    r.getNumeroCorrelativo(),
                    r.getFecha(),
                    r.getHoraInicio() + ":00 - " + r.getHoraFin() + ":00",
                    r.getCancha().getCodigo() + " (" + r.getCancha().getNombre() + ")",
                    r.getTitular().getNombres() + " " + r.getTitular().getApellidos(),
                    String.format("%.2f", r.calcularMontoTotal()),
                    String.format("%.2f", r.getAdelantoPagado()),
                    String.format("%.2f", r.calcularTotalIncidencias()),
                    r.getEstado()
                });
            }
        }
    }

    private void cargarAgendaDiaria() {
        modeloAgenda.setRowCount(0);
        if (cmbCanchaAgenda.getSelectedIndex() == -1) return;

        String codCancha = cmbCanchaAgenda.getSelectedItem().toString().split(" - ")[0];
        String fecha = txtFechaAgenda.getText().trim();
        if (!esFechaValida(fecha)) {
            JOptionPane.showMessageDialog(this, "Ingrese una fecha válida con formato AAAA-MM-DD.", "Validación", JOptionPane.WARNING_MESSAGE);
            txtFechaAgenda.requestFocus();
            return;
        }

        for (int h = 8; h < 23; h++) {
            Reserva r = gestionReservas.buscarReservaEnHora(codCancha, fecha, h);
            String franja = String.format("%02d:00 - %02d:00", h, h + 1);
            if (r == null) {
                modeloAgenda.addRow(new Object[]{franja, "LIBRE", "-", "-", "-"});
            } else {
                modeloAgenda.addRow(new Object[]{
                    franja,
                    "OCUPADO",
                    r.getNumeroCorrelativo(),
                    r.getTitular().getNombres() + " " + r.getTitular().getApellidos(),
                    r.getEstado()
                });
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarPaquete;
    private javax.swing.JButton btnAgregarServicio;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnConsultarAgenda;
    private javax.swing.JButton btnCrearReserva;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnFinalizar;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnIncidencia;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnVerTodas;
    private javax.swing.JComboBox cmbCanchaAgenda;
    private javax.swing.JComboBox cmbCanchas;
    private javax.swing.JComboBox cmbDuracion;
    private javax.swing.JComboBox cmbHoraInicio;
    private javax.swing.JComboBox cmbJugadores;
    private javax.swing.JLabel lblCancha;
    private javax.swing.JLabel lblCanchaAgenda;
    private javax.swing.JLabel lblDuracion;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblFechaAgenda;
    private javax.swing.JLabel lblFiltroFecha;
    private javax.swing.JLabel lblHora;
    private javax.swing.JLabel lblJugador;
    private javax.swing.JLabel lblParticipantes;
    private javax.swing.JLabel lblSecAgenda;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane spAgenda;
    private javax.swing.JScrollPane spReservas;
    private javax.swing.JTable tablaAgenda;
    private javax.swing.JTable tablaReservas;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtFechaAgenda;
    private javax.swing.JTextField txtFiltroFecha;
    private javax.swing.JTextField txtParticipantes;
    // End of variables declaration//GEN-END:variables
}

package vista;

import controlador.*;
import modelo.Empleado;
import modelo.Reserva;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MenuPrincipalFrame extends JFrame {
    private Empleado usuarioActual;
    private GestionPersonal gestionPersonal;
    private GestionCanchas gestionCanchas;
    private GestionReservas gestionReservas;
    private GestionJugadores gestionJugadores;
    private GestionServicios gestionServicios;
    private GestionComprobantes gestionComprobantes;
    private DefaultTableModel modeloReservas;

    public MenuPrincipalFrame(Empleado usuario, GestionPersonal gp, GestionCanchas gc, GestionReservas gr, GestionJugadores gj, GestionServicios gs, GestionComprobantes gcomp) {
        this.usuarioActual = usuario;
        this.gestionPersonal = gp;
        this.gestionCanchas = gc;
        this.gestionReservas = gr;
        this.gestionJugadores = gj;
        this.gestionServicios = gs;
        this.gestionComprobantes = gcomp;
        initComponents();
        aplicarEstilo();
        lblSesion.setText("Sesión: " + usuarioActual.getNombres() + " " + usuarioActual.getApellidos() + " | " + usuarioActual.getRol());
        modeloReservas = new DefaultTableModel(new String[]{"N° Reserva","Fecha","Horario","Cancha","Jugador","Total (S/.)","Estado"}, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        tablaReservas.setModel(modeloReservas);
        configurarPermisos();
        actualizarTablaReservas();
        setSize(980, 320);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSesion = new javax.swing.JLabel();
        lblAyuda = new javax.swing.JLabel();
        spReservas = new javax.swing.JScrollPane();
        tablaReservas = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuGestion = new javax.swing.JMenu();
        itemPersonal = new javax.swing.JMenuItem();
        itemCanchas = new javax.swing.JMenuItem();
        itemJugadores = new javax.swing.JMenuItem();
        itemServicios = new javax.swing.JMenuItem();
        menuOperaciones = new javax.swing.JMenu();
        itemAgenda = new javax.swing.JMenuItem();
        itemFacturacion = new javax.swing.JMenuItem();
        menuReportes = new javax.swing.JMenu();
        itemReportes = new javax.swing.JMenuItem();
        menuSistema = new javax.swing.JMenu();
        itemCerrarSesion = new javax.swing.JMenuItem();
        itemSalir = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Complejo Deportivo - Panel Principal");

        lblTitulo.setText("PANEL PRINCIPAL");

        lblSesion.setText("Sesión activa");

        lblAyuda.setText("Reservas registradas en el sistema");

        tablaReservas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spReservas.setViewportView(tablaReservas);

        btnActualizar.setText("Actualizar tabla");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        menuGestion.setText("Gestión");

        itemPersonal.setText("Gestión de Personal");
        itemPersonal.addActionListener(this::abrirPersonalActionPerformed);
        menuGestion.add(itemPersonal);

        itemCanchas.setText("Gestión de Canchas");
        itemCanchas.addActionListener(this::abrirCanchasActionPerformed);
        menuGestion.add(itemCanchas);

        itemJugadores.setText("Gestión de Jugadores");
        itemJugadores.addActionListener(this::abrirJugadoresActionPerformed);
        menuGestion.add(itemJugadores);

        itemServicios.setText("Servicios y Paquetes");
        itemServicios.addActionListener(this::abrirServiciosActionPerformed);
        menuGestion.add(itemServicios);

        menuBar.add(menuGestion);

        menuOperaciones.setText("Operaciones");

        itemAgenda.setText("Agenda y Reservas");
        itemAgenda.addActionListener(this::abrirAgendaActionPerformed);
        menuOperaciones.add(itemAgenda);

        itemFacturacion.setText("Facturación");
        itemFacturacion.addActionListener(this::abrirFacturacionActionPerformed);
        menuOperaciones.add(itemFacturacion);

        menuBar.add(menuOperaciones);

        menuReportes.setText("Reportes");

        itemReportes.setText("Reportes Gerenciales");
        itemReportes.addActionListener(this::abrirReportesActionPerformed);
        menuReportes.add(itemReportes);

        menuBar.add(menuReportes);

        menuSistema.setText("Sistema");

        itemCerrarSesion.setText("Cerrar Sesión");
        itemCerrarSesion.addActionListener(this::cerrarSesionActionPerformed);
        menuSistema.add(itemCerrarSesion);

        itemSalir.setText("Salir");
        itemSalir.addActionListener(this::salirActionPerformed);
        menuSistema.add(itemSalir);

        menuBar.add(menuSistema);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSesion)
                        .addGap(73, 73, 73)
                        .addComponent(lblAyuda))
                    .addComponent(btnActualizar)
                    .addComponent(spReservas, javax.swing.GroupLayout.PREFERRED_SIZE, 884, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(290, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAyuda)
                    .addComponent(lblSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spReservas, javax.swing.GroupLayout.DEFAULT_SIZE, 96, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnActualizar))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void aplicarEstilo() {
        tablaReservas.setRowHeight(20);
        tablaReservas.setAutoCreateRowSorter(true);
        tablaReservas.getTableHeader().setReorderingAllowed(false);
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        actualizarTablaReservas();
    }

    private void abrirPersonalActionPerformed(java.awt.event.ActionEvent evt) {
        new GestionPersonalFrame(gestionPersonal).setVisible(true);
    }

    private void abrirCanchasActionPerformed(java.awt.event.ActionEvent evt) {
        new GestionCanchasFrame(gestionCanchas, gestionReservas).setVisible(true);
    }

    private void abrirJugadoresActionPerformed(java.awt.event.ActionEvent evt) {
        new GestionJugadoresFrame(gestionJugadores, gestionReservas).setVisible(true);
    }

    private void abrirServiciosActionPerformed(java.awt.event.ActionEvent evt) {
        new GestionServiciosFrame(gestionServicios).setVisible(true);
    }

    private void abrirAgendaActionPerformed(java.awt.event.ActionEvent evt) {
        new AgendaReservasFrame(gestionReservas, gestionCanchas, gestionJugadores, gestionServicios, usuarioActual).setVisible(true);
    }

    private void abrirFacturacionActionPerformed(java.awt.event.ActionEvent evt) {
        new FacturacionFrame(gestionReservas, gestionComprobantes).setVisible(true);
    }

    private void abrirReportesActionPerformed(java.awt.event.ActionEvent evt) {
        ReportesGerenciales rep = new ReportesGerenciales(gestionCanchas, gestionReservas, gestionPersonal, gestionJugadores);
        new ReportesFrame(rep).setVisible(true);
    }

    private void cerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {
        new LoginFrame(gestionPersonal, gestionCanchas, gestionReservas, gestionJugadores, gestionServicios, gestionComprobantes).setVisible(true);
        dispose();
    }

    private void salirActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    private void configurarPermisos() {
        String rol = usuarioActual.getRol();
        boolean admin = rol.equalsIgnoreCase("Administrador");
        boolean recep = rol.equalsIgnoreCase("Recepcionista");
        boolean campo = rol.equalsIgnoreCase("Encargado de Cancha");
        itemPersonal.setVisible(admin); itemCanchas.setVisible(admin); itemServicios.setVisible(admin);
        itemJugadores.setVisible(recep); itemAgenda.setVisible(recep || campo); itemFacturacion.setVisible(recep);
        itemReportes.setVisible(admin);
        menuGestion.setVisible(admin || recep);
        menuOperaciones.setVisible(recep || campo);
        menuReportes.setVisible(admin);
    }

    private void actualizarTablaReservas() {
        modeloReservas.setRowCount(0);
        for (int i = 0; i < gestionReservas.getCantidad(); i++) {
            Reserva r = gestionReservas.obtener(i);
            modeloReservas.addRow(new Object[]{r.getNumeroCorrelativo(), r.getFecha(),
                r.getHoraInicio() + ":00 - " + r.getHoraFin() + ":00", r.getCancha().getCodigo(),
                r.getTitular().getNombres() + " " + r.getTitular().getApellidos(),
                String.format("%.2f", r.calcularMontoTotal()), r.getEstado()});
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JMenuItem itemAgenda;
    private javax.swing.JMenuItem itemCanchas;
    private javax.swing.JMenuItem itemCerrarSesion;
    private javax.swing.JMenuItem itemFacturacion;
    private javax.swing.JMenuItem itemJugadores;
    private javax.swing.JMenuItem itemPersonal;
    private javax.swing.JMenuItem itemReportes;
    private javax.swing.JMenuItem itemSalir;
    private javax.swing.JMenuItem itemServicios;
    private javax.swing.JLabel lblAyuda;
    private javax.swing.JLabel lblSesion;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuGestion;
    private javax.swing.JMenu menuOperaciones;
    private javax.swing.JMenu menuReportes;
    private javax.swing.JMenu menuSistema;
    private javax.swing.JScrollPane spReservas;
    private javax.swing.JTable tablaReservas;
    // End of variables declaration//GEN-END:variables
}

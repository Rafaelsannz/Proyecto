package vista;
import controlador.GestionComprobantes; import controlador.GestionReservas;
import modelo.Comprobante; import modelo.Reserva;
import javax.swing.*; import javax.swing.table.DefaultTableModel; import java.time.LocalDate;
public class FacturacionFrame extends JFrame {
    private GestionReservas gestionReservas; private GestionComprobantes gestionComprobantes;
    private DefaultTableModel modeloPendientes, modeloComprobantes;

    public FacturacionFrame(GestionReservas gr, GestionComprobantes gcomp) {
        this.gestionReservas=gr;
        this.gestionComprobantes=gcomp;
        initComponents();
        aplicarEstilo();
        setSize(1200, 660);
        setLocationRelativeTo(null);
        modeloPendientes = new DefaultTableModel(new String[]{"N° Res.","Fecha","Cancha","Titular","Subtotal","Adelanto","Estado"},0) { public boolean isCellEditable(int r,int c){return false;} }; tablaPendientes.setModel(modeloPendientes);
        modeloComprobantes = new DefaultTableModel(new String[]{"Serie","Tipo","Reserva N°","Fecha","Total","Saldo"},0) { public boolean isCellEditable(int r,int c){return false;} }; tablaComprobantes.setModel(modeloComprobantes);
        buttonGroupTipo.add(rbBoleta); buttonGroupTipo.add(rbFactura); rbBoleta.setSelected(true); txtRuc.setEnabled(false); txtRazonSocial.setEnabled(false);
        txtFechaEmision.setText(LocalDate.now().toString()); txtDetalle.setEditable(false); txtDetalle.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        tablaComprobantes.getSelectionModel().addListSelectionListener(e -> { if(!e.getValueIsAdjusting()){ int f=tablaComprobantes.getSelectedRow(); if(f!=-1){ f=tablaComprobantes.convertRowIndexToModel(f); String serie=modeloComprobantes.getValueAt(f,0).toString(); Comprobante c=gestionComprobantes.buscarPorSerie(serie); if(c!=null) txtDetalle.setText(c.generarTextoComprobante()); } } });
        cargarTablas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroupTipo = new javax.swing.ButtonGroup();
        lblTitulo = new javax.swing.JLabel();
        lblPendientes = new javax.swing.JLabel();
        lblEmitidos = new javax.swing.JLabel();
        spPendientes = new javax.swing.JScrollPane();
        tablaPendientes = new javax.swing.JTable();
        spComprobantes = new javax.swing.JScrollPane();
        tablaComprobantes = new javax.swing.JTable();
        rbBoleta = new javax.swing.JRadioButton();
        rbFactura = new javax.swing.JRadioButton();
        lblFechaEmision = new javax.swing.JLabel();
        txtFechaEmision = new javax.swing.JTextField();
        lblRuc = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        lblRazonSocial = new javax.swing.JLabel();
        txtRazonSocial = new javax.swing.JTextField();
        btnEmitir = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        lblVistaPrevia = new javax.swing.JLabel();
        spDetalle = new javax.swing.JScrollPane();
        txtDetalle = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Liquidación y Facturación Automática (RF07)");

        lblTitulo.setText("LIQUIDACIÓN Y FACTURACIÓN");

        lblPendientes.setText("Reservas finalizadas sin comprobante");

        lblEmitidos.setText("Comprobantes emitidos");

        tablaPendientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spPendientes.setViewportView(tablaPendientes);

        tablaComprobantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spComprobantes.setViewportView(tablaComprobantes);

        rbBoleta.setText("Boleta de venta");
        rbBoleta.addActionListener(this::rbBoletaActionPerformed);

        rbFactura.setText("Factura (requiere RUC)");
        rbFactura.addActionListener(this::rbFacturaActionPerformed);

        lblFechaEmision.setText("Fecha de emisión:");

        lblRuc.setText("RUC (11 dígitos):");

        lblRazonSocial.setText("Razón social:");

        btnEmitir.setText("Emitir comprobante");
        btnEmitir.addActionListener(this::btnEmitirActionPerformed);

        btnRefrescar.setText("Actualizar tablas");
        btnRefrescar.addActionListener(this::btnRefrescarActionPerformed);

        lblVistaPrevia.setText("Vista previa del comprobante");

        spDetalle.setViewportView(txtDetalle);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPendientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spPendientes, javax.swing.GroupLayout.PREFERRED_SIZE, 570, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEmitidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spComprobantes, javax.swing.GroupLayout.PREFERRED_SIZE, 570, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(rbBoleta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(rbFactura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(lblFechaEmision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtFechaEmision, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblRuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblRazonSocial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtRazonSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEmitir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRefrescar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblVistaPrevia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 600, Short.MAX_VALUE))
                .addGap(18, 18, 18)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPendientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEmitidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spPendientes, javax.swing.GroupLayout.PREFERRED_SIZE, 140, Short.MAX_VALUE)
                    .addComponent(spComprobantes, javax.swing.GroupLayout.PREFERRED_SIZE, 140, Short.MAX_VALUE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbBoleta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbFactura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFechaEmision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaEmision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRazonSocial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtRazonSocial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEmitir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefrescar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(lblVistaPrevia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(spDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 220, Short.MAX_VALUE)
                .addGap(12, 12, 12)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void aplicarEstilo() {
        tablaPendientes.setRowHeight(20);
        tablaPendientes.setAutoCreateRowSorter(true);
        tablaPendientes.getTableHeader().setReorderingAllowed(false);
        tablaComprobantes.setRowHeight(20);
        tablaComprobantes.setAutoCreateRowSorter(true);
        tablaComprobantes.getTableHeader().setReorderingAllowed(false);
    }

    private void rbBoletaActionPerformed(java.awt.event.ActionEvent evt) {
        txtRuc.setEnabled(false); txtRazonSocial.setEnabled(false);
    }

    private void rbFacturaActionPerformed(java.awt.event.ActionEvent evt) {
        txtRuc.setEnabled(true); txtRazonSocial.setEnabled(true);
    }

    private void btnEmitirActionPerformed(java.awt.event.ActionEvent evt) {
        emitirComprobante();
    }

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {
        cargarTablas();
    }

    private void emitirComprobante() {
        int fila = tablaPendientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una reserva lista para facturar.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int nro = (int) modeloPendientes.getValueAt(tablaPendientes.convertRowIndexToModel(fila), 0);
        Reserva r = gestionReservas.buscarPorNumero(nro);
        String fecha = txtFechaEmision.getText().trim();
        try {
            LocalDate.parse(fecha);
        } catch (java.time.format.DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una fecha de emisión válida (AAAA-MM-DD).", "Validación", JOptionPane.WARNING_MESSAGE);
            txtFechaEmision.requestFocus();
            return;
        }

        Comprobante emitido;
        if (rbBoleta.isSelected()) {
            String nombre = r.getTitular().getNombres() + " " + r.getTitular().getApellidos();
            emitido = gestionComprobantes.emitirBoleta(r, fecha, r.getTitular().getDni(), nombre);
        } else {
            String ruc = txtRuc.getText().trim();
            String razon = txtRazonSocial.getText().trim();
            if (!gestionComprobantes.validarRuc(ruc) || razon.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Para Factura debe ingresar un RUC de 11 números y la Razón Social.",
                        "Validación RF07", JOptionPane.WARNING_MESSAGE);
                return;
            }
            emitido = gestionComprobantes.emitirFactura(r, fecha, ruc, razon);
        }

        if (emitido != null) {
            txtDetalle.setText(emitido.generarTextoComprobante());
            JOptionPane.showMessageDialog(this, "Comprobante " + emitido.getNumeroSerie() + " emitido correctamente.");
            cargarTablas();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo emitir el comprobante (ya facturada o estado inválido).",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarTablas() {
        modeloPendientes.setRowCount(0);
        for (int i = 0; i < gestionReservas.getCantidad(); i++) {
            Reserva r = gestionReservas.obtener(i);
            boolean estadoValido = r.getEstado().equals("Finalizada");
            boolean yaFacturada = gestionComprobantes.buscarPorReserva(r.getNumeroCorrelativo()) != null;
            if (estadoValido && !yaFacturada) {
                modeloPendientes.addRow(new Object[]{
                    r.getNumeroCorrelativo(),
                    r.getFecha(),
                    r.getCancha().getCodigo(),
                    r.getTitular().getNombres() + " " + r.getTitular().getApellidos(),
                    String.format("S/. %.2f", r.calcularMontoTotal()),
                    String.format("S/. %.2f", r.getAdelantoPagado()),
                    r.getEstado()
                });
            }
        }

        modeloComprobantes.setRowCount(0);
        for (int i = 0; i < gestionComprobantes.getCantidad(); i++) {
            Comprobante c = gestionComprobantes.obtener(i);
            modeloComprobantes.addRow(new Object[]{
                c.getNumeroSerie(),
                c.getTipoComprobante(),
                c.getReservaAsociada().getNumeroCorrelativo(),
                c.getFechaEmision(),
                String.format("S/. %.2f", c.calcularTotal()),
                String.format("S/. %.2f", c.calcularSaldoPendiente())
            });
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEmitir;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.ButtonGroup buttonGroupTipo;
    private javax.swing.JLabel lblEmitidos;
    private javax.swing.JLabel lblFechaEmision;
    private javax.swing.JLabel lblPendientes;
    private javax.swing.JLabel lblRazonSocial;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVistaPrevia;
    private javax.swing.JRadioButton rbBoleta;
    private javax.swing.JRadioButton rbFactura;
    private javax.swing.JScrollPane spComprobantes;
    private javax.swing.JScrollPane spDetalle;
    private javax.swing.JScrollPane spPendientes;
    private javax.swing.JTable tablaComprobantes;
    private javax.swing.JTable tablaPendientes;
    private javax.swing.JTextArea txtDetalle;
    private javax.swing.JTextField txtFechaEmision;
    private javax.swing.JTextField txtRazonSocial;
    private javax.swing.JTextField txtRuc;
    // End of variables declaration//GEN-END:variables
}

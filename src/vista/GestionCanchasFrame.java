package vista;
import controlador.GestionCanchas;
import controlador.GestionReservas;
import modelo.Cancha; import modelo.CanchaFutbol11; import modelo.CanchaFutbol5; import modelo.CanchaFutbol7;
import javax.swing.*; import javax.swing.table.DefaultTableModel;
public class GestionCanchasFrame extends JFrame {
    private GestionCanchas gestionCanchas;
    private GestionReservas gestionReservas;
    private DefaultTableModel modeloTabla;

    public GestionCanchasFrame(GestionCanchas gc, GestionReservas gr) {
        this.gestionCanchas = gc;
        this.gestionReservas = gr;
        initComponents();
        aplicarEstilo();
        setSize(1010, 370);
        setLocationRelativeTo(null);
        modeloTabla = new DefaultTableModel(new String[]{"Código","Nombre","Tipo","Capacidad","Tarifa Diurna","Tarifa Nocturna","Estado"},0) { public boolean isCellEditable(int r,int c){return false;} };
        tabla.setModel(modeloTabla);
        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Fútbol 5","Fútbol 7","Fútbol 11"}));
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Disponible","Ocupada","En Mantenimiento"}));
        tabla.getSelectionModel().addListSelectionListener(e -> { int f=tabla.getSelectedRow(); if(f!=-1){ f=tabla.convertRowIndexToModel(f); txtCodigo.setText(modeloTabla.getValueAt(f,0).toString()); txtNombre.setText(modeloTabla.getValueAt(f,1).toString()); cmbTipo.setSelectedItem(modeloTabla.getValueAt(f,2).toString()); txtTarifa.setText(modeloTabla.getValueAt(f,4).toString().replace("S/. ","")); cmbEstado.setSelectedItem(modeloTabla.getValueAt(f,6).toString()); }});
        cargarTabla();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTarifa = new javax.swing.JLabel();
        txtTarifa = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox();
        lblRecargo = new javax.swing.JLabel();
        lblRecargoInfo = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Canchas y Tarifas (RF02)");

        lblTitulo.setText("GESTIÓN DE CANCHAS Y TARIFAS");

        lblCodigo.setText("Código:");

        lblTipo.setText("Tipo:");

        lblNombre.setText("Nombre:");

        lblTarifa.setText("Tarifa base por hora (S/.):");

        lblEstado.setText("Estado:");

        lblRecargo.setText("Recargo nocturno:");

        lblRecargoInfo.setText("F5: +15%   |   F7: +20%   |   F11: +30% (desde las 18:00)");

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(this::btnModificarActionPerformed);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spTabla.setViewportView(tabla);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(spTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 927, Short.MAX_VALUE)
                        .addContainerGap(145, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNombre)
                                    .addComponent(lblEstado))
                                .addGap(26, 26, 26)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNombre)
                                    .addComponent(cmbEstado, 0, 342, Short.MAX_VALUE)))
                            .addComponent(lblTitulo)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(lblCodigo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(45, 45, 45)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblRecargo)
                                    .addComponent(lblTarifa))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 336, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(lblRecargoInfo))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblTipo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(125, 125, 125))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegistrar)
                        .addGap(18, 18, 18)
                        .addComponent(btnModificar)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)
                        .addGap(138, 138, 138))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitulo)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCodigo)
                    .addComponent(lblTipo)
                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTarifa)
                    .addComponent(lblNombre)
                    .addComponent(txtTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblRecargo)
                        .addComponent(lblRecargoInfo)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar)
                    .addComponent(btnLimpiar))
                .addGap(18, 18, 18)
                .addComponent(spTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void aplicarEstilo() {
        tabla.setRowHeight(20);
        tabla.setAutoCreateRowSorter(true);
        tabla.getTableHeader().setReorderingAllowed(false);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        registrarCancha();
    }

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {
        modificarCancha();
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        eliminarCancha();
    }

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
    }

private void registrarCancha() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String tipo = cmbTipo.getSelectedItem().toString();
        String estado = cmbEstado.getSelectedItem().toString();

        if (codigo.isEmpty() || nombre.isEmpty() || txtTarifa.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete código, nombre y tarifa base.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double tarifa;
        try {
            tarifa = Double.parseDouble(txtTarifa.getText().trim());
            if (!Double.isFinite(tarifa) || tarifa <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una tarifa numérica mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (estado.equals("Ocupada")) {
            JOptionPane.showMessageDialog(this, "Una cancha nueva solo puede registrarse como Disponible o En Mantenimiento.\n"
                    + "El estado Ocupada lo asigna el sistema al iniciar un partido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cancha nueva;
        if (tipo.equals("Fútbol 5")) {
            nueva = new CanchaFutbol5(codigo, nombre, tarifa);
        } else if (tipo.equals("Fútbol 7")) {
            nueva = new CanchaFutbol7(codigo, nombre, tarifa);
        } else {
            nueva = new CanchaFutbol11(codigo, nombre, tarifa);
        }
        nueva.setEstado(estado);

        if (gestionCanchas.registrar(nueva)) {
            JOptionPane.showMessageDialog(this, "Cancha registrada correctamente.");
            cargarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar: código repetido o capacidad llena.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarCancha() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String estado = cmbEstado.getSelectedItem().toString();

        if (codigo.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione una cancha de la tabla.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double tarifa;
        try {
            tarifa = Double.parseDouble(txtTarifa.getText().trim());
            if (!Double.isFinite(tarifa) || tarifa <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tarifa inválida.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Cancha actual = gestionCanchas.buscarPorCodigo(codigo);
        if (actual == null) {
            JOptionPane.showMessageDialog(this, "No se encontró la cancha con código " + codigo, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (estado.equals("Ocupada") && !actual.getEstado().equals("Ocupada")) {
            JOptionPane.showMessageDialog(this, "No puede marcar la cancha como Ocupada manualmente.\n"
                    + "Ese estado lo asigna el Encargado al iniciar un partido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (actual.getEstado().equals("Ocupada") && !estado.equals("Ocupada")) {
            JOptionPane.showMessageDialog(this, "La cancha tiene un partido en juego; su estado no puede cambiarse ahora.\n"
                    + "Se actualizarán solo el nombre y la tarifa.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }

        if (gestionCanchas.modificar(codigo, nombre, tarifa, estado)) {
            JOptionPane.showMessageDialog(this, "Cancha actualizada correctamente.");
            cargarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró la cancha con código " + codigo,
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarCancha() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione una cancha.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gestionReservas.tieneReservasActivasCancha(codigo)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: la cancha tiene reservas pendientes, confirmadas o en juego.",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar la cancha " + codigo + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (gestionCanchas.eliminar(codigo)) {
                JOptionPane.showMessageDialog(this, "Cancha eliminada.");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la cancha.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (int i = 0; i < gestionCanchas.getCantidad(); i++) {
            Cancha c = gestionCanchas.obtener(i);
            modeloTabla.addRow(new Object[]{
                c.getCodigo(),
                c.getNombre(),
                c.getTipo(),
                c.getCapacidadMax(),
                String.format("S/. %.2f", c.calcularTarifaHora(10)),
                String.format("S/. %.2f", c.calcularTarifaHora(19)),
                c.getEstado()
            });
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtTarifa.setText("");
        cmbTipo.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox cmbEstado;
    private javax.swing.JComboBox cmbTipo;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblRecargo;
    private javax.swing.JLabel lblRecargoInfo;
    private javax.swing.JLabel lblTarifa;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTarifa;
    // End of variables declaration//GEN-END:variables
}

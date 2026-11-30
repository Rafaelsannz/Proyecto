package vista;
import controlador.GestionServicios;
import modelo.PaquetePromocional; import modelo.ServicioAdicional;
import javax.swing.*; import javax.swing.table.DefaultTableModel;
public class GestionServiciosFrame extends JFrame {
    private GestionServicios gestionServicios;
    private DefaultTableModel modeloServicios, modeloPaquetes;

    public GestionServiciosFrame(GestionServicios gs) {
        this.gestionServicios = gs;
        initComponents();
        aplicarEstilo();
        setSize(1160, 580);
        setLocationRelativeTo(null);
        modeloServicios = new DefaultTableModel(new String[]{"Código","Nombre","Precio Unitario","Stock"},0) { public boolean isCellEditable(int r,int c){return false;} };
        tablaServicios.setModel(modeloServicios);
        modeloPaquetes = new DefaultTableModel(new String[]{"Código","Nombre","Precio Cerrado","Servicios Incluidos"},0) { public boolean isCellEditable(int r,int c){return false;} };
        tablaPaquetes.setModel(modeloPaquetes);
        tablaServicios.getSelectionModel().addListSelectionListener(e -> { if(!e.getValueIsAdjusting()) seleccionarServicio(); });
        tablaPaquetes.getSelectionModel().addListSelectionListener(e -> { if(!e.getValueIsAdjusting()) seleccionarPaquete(); });
        actualizarComboServicios();
        cargarTablaServicios();
        cargarTablaPaquetes();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSecServicios = new javax.swing.JLabel();
        lblCodServ = new javax.swing.JLabel();
        txtCodServ = new javax.swing.JTextField();
        lblNomServ = new javax.swing.JLabel();
        txtNomServ = new javax.swing.JTextField();
        lblPrecioServ = new javax.swing.JLabel();
        txtPrecioServ = new javax.swing.JTextField();
        lblStockServ = new javax.swing.JLabel();
        txtStockServ = new javax.swing.JTextField();
        btnRegServ = new javax.swing.JButton();
        btnModServ = new javax.swing.JButton();
        btnEliServ = new javax.swing.JButton();
        lblSecPaquetes = new javax.swing.JLabel();
        lblCodPaq = new javax.swing.JLabel();
        txtCodPaq = new javax.swing.JTextField();
        lblNomPaq = new javax.swing.JLabel();
        txtNomPaq = new javax.swing.JTextField();
        lblPrecioPaq = new javax.swing.JLabel();
        txtPrecioPaq = new javax.swing.JTextField();
        lblServicioPaq = new javax.swing.JLabel();
        cmbServiciosDisponibles = new javax.swing.JComboBox();
        btnAgregarServAPaquete = new javax.swing.JButton();
        btnRegPaq = new javax.swing.JButton();
        btnModPaq = new javax.swing.JButton();
        btnEliPaq = new javax.swing.JButton();
        lblTablaServ = new javax.swing.JLabel();
        lblTablaPaq = new javax.swing.JLabel();
        spServicios = new javax.swing.JScrollPane();
        tablaServicios = new javax.swing.JTable();
        spPaquetes = new javax.swing.JScrollPane();
        tablaPaquetes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Servicios Adicionales y Paquetes (RF04)");

        lblTitulo.setText("SERVICIOS ADICIONALES Y PAQUETES");

        lblSecServicios.setText("1. SERVICIOS ADICIONALES");

        lblCodServ.setText("Código:");

        lblNomServ.setText("Nombre:");

        lblPrecioServ.setText("Precio unitario (S/.):");

        lblStockServ.setText("Stock:");

        btnRegServ.setText("Registrar servicio");
        btnRegServ.addActionListener(this::btnRegServActionPerformed);

        btnModServ.setText("Modificar");
        btnModServ.addActionListener(this::btnModServActionPerformed);

        btnEliServ.setText("Eliminar");
        btnEliServ.addActionListener(this::btnEliServActionPerformed);

        lblSecPaquetes.setText("2. PAQUETES PROMOCIONALES");

        lblCodPaq.setText("Código:");

        lblNomPaq.setText("Nombre:");

        lblPrecioPaq.setText("Precio cerrado (S/.):");

        lblServicioPaq.setText("Servicio para agregar:");

        btnAgregarServAPaquete.setText("Añadir servicio al paquete");
        btnAgregarServAPaquete.addActionListener(this::btnAgregarServAPaqueteActionPerformed);

        btnRegPaq.setText("Crear paquete");
        btnRegPaq.addActionListener(this::btnRegPaqActionPerformed);

        btnModPaq.setText("Modificar paquete");
        btnModPaq.addActionListener(this::btnModPaqActionPerformed);

        btnEliPaq.setText("Eliminar paquete");
        btnEliPaq.addActionListener(this::btnEliPaqActionPerformed);

        lblTablaServ.setText("Listado de servicios");

        lblTablaPaq.setText("Listado de paquetes");

        tablaServicios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spServicios.setViewportView(tablaServicios);

        tablaPaquetes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        spPaquetes.setViewportView(tablaPaquetes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSecServicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCodServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtCodServ, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(lblNomServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtNomServ, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(lblPrecioServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtPrecioServ, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(lblStockServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtStockServ, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnModServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnEliServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblSecPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCodPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtCodPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(lblNomPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtNomPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(lblPrecioPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtPrecioPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblServicioPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(cmbServiciosDisponibles, 0, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnAgregarServAPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnModPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnEliPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTablaServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 530, Short.MAX_VALUE))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTablaPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 530, Short.MAX_VALUE))))
                .addGap(20, 20, 20)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblSecServicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNomServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrecioServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrecioServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblStockServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStockServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblSecPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNomPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrecioPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrecioPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblServicioPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbServiciosDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregarServAPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTablaServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTablaPaq, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 160, Short.MAX_VALUE)
                    .addComponent(spPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 160, Short.MAX_VALUE))
                .addGap(14, 14, 14)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void aplicarEstilo() {
        tablaServicios.setRowHeight(20);
        tablaServicios.setAutoCreateRowSorter(true);
        tablaServicios.getTableHeader().setReorderingAllowed(false);
        tablaPaquetes.setRowHeight(20);
        tablaPaquetes.setAutoCreateRowSorter(true);
        tablaPaquetes.getTableHeader().setReorderingAllowed(false);
    }

    private void btnRegServActionPerformed(java.awt.event.ActionEvent evt) {
        registrarServicio();
    }

    private void btnModServActionPerformed(java.awt.event.ActionEvent evt) {
        modificarServicio();
    }

    private void btnEliServActionPerformed(java.awt.event.ActionEvent evt) {
        eliminarServicio();
    }

    private void btnAgregarServAPaqueteActionPerformed(java.awt.event.ActionEvent evt) {
        agregarServicioPaquete();
    }

    private void btnRegPaqActionPerformed(java.awt.event.ActionEvent evt) {
        registrarPaquete();
    }

    private void btnModPaqActionPerformed(java.awt.event.ActionEvent evt) {
        modificarPaquete();
    }

    private void btnEliPaqActionPerformed(java.awt.event.ActionEvent evt) {
        eliminarPaquete();
    }

    private void seleccionarServicio() {
        int f=tablaServicios.getSelectedRow(); if(f!=-1){ f=tablaServicios.convertRowIndexToModel(f); txtCodServ.setText(modeloServicios.getValueAt(f,0).toString()); txtNomServ.setText(modeloServicios.getValueAt(f,1).toString()); txtPrecioServ.setText(modeloServicios.getValueAt(f,2).toString().replace("S/. ","")); txtStockServ.setText(modeloServicios.getValueAt(f,3).toString()); }
    }
    private void seleccionarPaquete() {
        int f=tablaPaquetes.getSelectedRow(); if(f!=-1){ f=tablaPaquetes.convertRowIndexToModel(f); txtCodPaq.setText(modeloPaquetes.getValueAt(f,0).toString()); txtNomPaq.setText(modeloPaquetes.getValueAt(f,1).toString()); txtPrecioPaq.setText(modeloPaquetes.getValueAt(f,2).toString().replace("S/. ","")); }
    }
    private void registrarServicio() {
        try {
            String cod=txtCodServ.getText().trim(), nom=txtNomServ.getText().trim();
            double precio=Double.parseDouble(txtPrecioServ.getText().trim()); int stock=Integer.parseInt(txtStockServ.getText().trim());
            if(cod.isEmpty()||nom.isEmpty()||!Double.isFinite(precio)||precio<0||stock<0){ JOptionPane.showMessageDialog(this,"Verifique los datos ingresados.","Validación",JOptionPane.WARNING_MESSAGE); return; }
            if(gestionServicios.registrarServicio(new ServicioAdicional(cod,nom,precio,stock))){ JOptionPane.showMessageDialog(this,"Servicio registrado."); cargarTablaServicios(); actualizarComboServicios(); }
            else JOptionPane.showMessageDialog(this,"Código duplicado o capacidad llena.","Error",JOptionPane.ERROR_MESSAGE);
        } catch(NumberFormatException ex){ JOptionPane.showMessageDialog(this,"Precio y stock deben ser numéricos.","Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void modificarServicio() {
        try { if(gestionServicios.modificarServicio(txtCodServ.getText().trim(),txtNomServ.getText().trim(),Double.parseDouble(txtPrecioServ.getText().trim()),Integer.parseInt(txtStockServ.getText().trim()))){ JOptionPane.showMessageDialog(this,"Servicio actualizado."); cargarTablaServicios(); cargarTablaPaquetes(); actualizarComboServicios(); } else JOptionPane.showMessageDialog(this,"No se encontró el servicio.","Error",JOptionPane.ERROR_MESSAGE); }
        catch(NumberFormatException ex){ JOptionPane.showMessageDialog(this,"Precio y stock inválidos.","Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void eliminarServicio() {
        if(gestionServicios.servicioIncluidoEnPaquete(txtCodServ.getText().trim())){ JOptionPane.showMessageDialog(this,"No se puede eliminar: el servicio forma parte de un paquete promocional.","Validación",JOptionPane.WARNING_MESSAGE); return; }
        if(gestionServicios.eliminarServicio(txtCodServ.getText().trim())){ JOptionPane.showMessageDialog(this,"Servicio eliminado."); cargarTablaServicios(); actualizarComboServicios(); }
        else JOptionPane.showMessageDialog(this,"Seleccione un servicio válido.","Error",JOptionPane.ERROR_MESSAGE);
    }
    private void registrarPaquete() {
        try { String cod=txtCodPaq.getText().trim(), nom=txtNomPaq.getText().trim(); double precio=Double.parseDouble(txtPrecioPaq.getText().trim());
            if(cod.isEmpty()||nom.isEmpty()||!Double.isFinite(precio)||precio<0){ JOptionPane.showMessageDialog(this,"Complete código, nombre y precio.","Validación",JOptionPane.WARNING_MESSAGE); return; }
            if(gestionServicios.registrarPaquete(new PaquetePromocional(cod,nom,precio,10))){ JOptionPane.showMessageDialog(this,"Paquete creado. Ahora puede añadir servicios."); cargarTablaPaquetes(); }
            else JOptionPane.showMessageDialog(this,"Código duplicado o capacidad llena.","Error",JOptionPane.ERROR_MESSAGE);
        } catch(NumberFormatException ex){ JOptionPane.showMessageDialog(this,"Ingrese un precio válido.","Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void agregarServicioPaquete() {
        PaquetePromocional paq=gestionServicios.buscarPaquete(txtCodPaq.getText().trim());
        if(paq==null||cmbServiciosDisponibles.getSelectedIndex()==-1){ JOptionPane.showMessageDialog(this,"Seleccione un paquete y un servicio.","Validación",JOptionPane.WARNING_MESSAGE); return; }
        String cod=cmbServiciosDisponibles.getSelectedItem().toString().split(" - ")[0]; ServicioAdicional serv=gestionServicios.buscarServicio(cod);
        if(serv!=null && paq.agregarServicio(serv)){ JOptionPane.showMessageDialog(this,"Servicio añadido al paquete."); cargarTablaPaquetes(); }
        else JOptionPane.showMessageDialog(this,"No se pudo añadir el servicio.","Error",JOptionPane.ERROR_MESSAGE);
    }
    private void modificarPaquete() {
        try { if(gestionServicios.modificarPaquete(txtCodPaq.getText().trim(),txtNomPaq.getText().trim(),Double.parseDouble(txtPrecioPaq.getText().trim()))){ JOptionPane.showMessageDialog(this,"Paquete modificado."); cargarTablaPaquetes(); } else JOptionPane.showMessageDialog(this,"No se encontró el paquete.","Error",JOptionPane.ERROR_MESSAGE); }
        catch(NumberFormatException ex){ JOptionPane.showMessageDialog(this,"Precio inválido.","Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void eliminarPaquete() {
        if(gestionServicios.eliminarPaquete(txtCodPaq.getText().trim())){ JOptionPane.showMessageDialog(this,"Paquete eliminado."); cargarTablaPaquetes(); }
        else JOptionPane.showMessageDialog(this,"Seleccione un paquete válido.","Error",JOptionPane.ERROR_MESSAGE);
    }

    private void cargarTablaServicios() {
        modeloServicios.setRowCount(0);
        for (int i = 0; i < gestionServicios.getCantServicios(); i++) {
            ServicioAdicional s = gestionServicios.obtenerServicio(i);
            modeloServicios.addRow(new Object[]{
                s.getCodigo(), s.getNombre(), String.format("S/. %.2f", s.getPrecioUnitario()), s.getStockDisponible()
            });
        }
    }

    private void cargarTablaPaquetes() {
        modeloPaquetes.setRowCount(0);
        for (int i = 0; i < gestionServicios.getCantPaquetes(); i++) {
            PaquetePromocional p = gestionServicios.obtenerPaquete(i);
            modeloPaquetes.addRow(new Object[]{
                p.getCodigo(), p.getNombre(), String.format("S/. %.2f", p.getPrecioPromocional()), p.getResumenServicios()
            });
        }
    }

    private void actualizarComboServicios() {
        cmbServiciosDisponibles.removeAllItems();
        for (int i = 0; i < gestionServicios.getCantServicios(); i++) {
            ServicioAdicional s = gestionServicios.obtenerServicio(i);
            cmbServiciosDisponibles.addItem(s.getCodigo() + " - " + s.getNombre());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarServAPaquete;
    private javax.swing.JButton btnEliPaq;
    private javax.swing.JButton btnEliServ;
    private javax.swing.JButton btnModPaq;
    private javax.swing.JButton btnModServ;
    private javax.swing.JButton btnRegPaq;
    private javax.swing.JButton btnRegServ;
    private javax.swing.JComboBox cmbServiciosDisponibles;
    private javax.swing.JLabel lblCodPaq;
    private javax.swing.JLabel lblCodServ;
    private javax.swing.JLabel lblNomPaq;
    private javax.swing.JLabel lblNomServ;
    private javax.swing.JLabel lblPrecioPaq;
    private javax.swing.JLabel lblPrecioServ;
    private javax.swing.JLabel lblSecPaquetes;
    private javax.swing.JLabel lblSecServicios;
    private javax.swing.JLabel lblServicioPaq;
    private javax.swing.JLabel lblStockServ;
    private javax.swing.JLabel lblTablaPaq;
    private javax.swing.JLabel lblTablaServ;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane spPaquetes;
    private javax.swing.JScrollPane spServicios;
    private javax.swing.JTable tablaPaquetes;
    private javax.swing.JTable tablaServicios;
    private javax.swing.JTextField txtCodPaq;
    private javax.swing.JTextField txtCodServ;
    private javax.swing.JTextField txtNomPaq;
    private javax.swing.JTextField txtNomServ;
    private javax.swing.JTextField txtPrecioPaq;
    private javax.swing.JTextField txtPrecioServ;
    private javax.swing.JTextField txtStockServ;
    // End of variables declaration//GEN-END:variables
}

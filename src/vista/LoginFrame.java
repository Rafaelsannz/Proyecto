package vista;

import controlador.*;
import modelo.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private GestionPersonal gestionPersonal;
    private GestionCanchas gestionCanchas;
    private GestionReservas gestionReservas;
    private GestionJugadores gestionJugadores;
    private GestionServicios gestionServicios;
    private GestionComprobantes gestionComprobantes;

    // Constructor sin argumentos: permite iniciar el proyecto directamente desde este JFrame.
    public LoginFrame() {
        crearDatosIniciales();
        prepararVentana();
    }

    // Constructor utilizado al cerrar sesión, para conservar los datos en memoria.
    public LoginFrame(GestionPersonal gp, GestionCanchas gc, GestionReservas gr,
            GestionJugadores gj, GestionServicios gs, GestionComprobantes gcomp) {
        this.gestionPersonal = gp;
        this.gestionCanchas = gc;
        this.gestionReservas = gr;
        this.gestionJugadores = gj;
        this.gestionServicios = gs;
        this.gestionComprobantes = gcomp;
        prepararVentana();
    }

    private void prepararVentana() {
        initComponents();
        getRootPane().setDefaultButton(btnIngresar);   // Enter = Ingresar
        setSize(520, 260);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    // Datos de prueba sencillos, inicializados desde el propio JFrame.
    private void crearDatosIniciales() {
        gestionPersonal = new GestionPersonal(50);
        gestionCanchas = new GestionCanchas(30);
        gestionReservas = new GestionReservas(200);
        gestionJugadores = new GestionJugadores(150);
        gestionServicios = new GestionServicios(40, 20);
        gestionComprobantes = new GestionComprobantes(200);

        Empleado admin = new Administrador("11111111", "Admin", "General", "admin", "admin123");
        Empleado recep = new Recepcionista("22222222", "Carlos", "Recepción", "recep", "recep123");
        Empleado campo = new EncargadoCancha("33333333", "Marcos", "Canchas", "campo", "campo123");
        gestionPersonal.registrar(admin);
        gestionPersonal.registrar(recep);
        gestionPersonal.registrar(campo);

        Cancha c5 = new CanchaFutbol5("F5-01", "Cancha Los Galácticos", 60.0);
        Cancha c7 = new CanchaFutbol7("F7-01", "Cancha El Monumental", 90.0);
        Cancha c11 = new CanchaFutbol11("F11-01", "Cancha Estadio Central", 150.0);
        gestionCanchas.registrar(c5);
        gestionCanchas.registrar(c7);
        gestionCanchas.registrar(c11);

        gestionJugadores.registrar("44444444", "Luis", "Guerrero", "987654321", "luis@mail.com");
        gestionJugadores.registrar("55555555", "Mateo", "Quispe", "912345678", "mateo@mail.com");
        Jugador j1 = gestionJugadores.buscarPorDni("44444444");
        Jugador j2 = gestionJugadores.buscarPorDni("55555555");

        ServicioAdicional pelota = new ServicioAdicional("S-01", "Alquiler de Pelota", 15.0, 20);
        ServicioAdicional chalecos = new ServicioAdicional("S-02", "Juego de Chalecos", 20.0, 15);
        ServicioAdicional arbitro = new ServicioAdicional("S-03", "Servicio de Árbitro", 50.0, 5);
        gestionServicios.registrarServicio(pelota);
        gestionServicios.registrarServicio(chalecos);
        gestionServicios.registrarServicio(arbitro);

        PaquetePromocional nocturno = new PaquetePromocional("P-01", "Juego Nocturno", 70.0, 5);
        nocturno.agregarServicio(pelota);
        nocturno.agregarServicio(chalecos);
        nocturno.agregarServicio(arbitro);
        gestionServicios.registrarPaquete(nocturno);

        gestionReservas.registrarReserva(j1, c5, "2026-11-20", 17, 2, 10, recep);
        Reserva r1 = gestionReservas.obtenerUltimaReserva();
        r1.agregarServicio(pelota, 1);
        r1.registrarAdelanto();
        r1.iniciarPartido();
        r1.setEncargadoCancha(campo);

        gestionReservas.registrarReserva(j2, c7, "2026-11-20", 19, 2, 14, recep);
        Reserva r2 = gestionReservas.obtenerUltimaReserva();
        r2.agregarPaquete(nocturno);
        r2.registrarAdelanto();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnIngresar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Acceso al Sistema - Complejo Deportivo");

        lblTitulo.setText("COMPLEJO DEPORTIVO");

        lblSubtitulo.setText("Sistema de gestión de reservas y canchas");

        lblUsuario.setText("Usuario:");

        txtUsuario.addActionListener(this::txtUsuarioActionPerformed);

        lblPassword.setText("Contraseña:");

        btnIngresar.setText("Ingresar");
        btnIngresar.addActionListener(this::btnIngresarActionPerformed);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(this::btnSalirActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSalir)
                        .addGap(18, 18, 18)
                        .addComponent(btnIngresar)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblPassword)
                                .addGap(4, 4, 4))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(lblUsuario)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtPassword)
                            .addComponent(txtUsuario))
                        .addContainerGap())))
            .addGroup(layout.createSequentialGroup()
                .addGap(161, 161, 161)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSubtitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(lblTitulo)))
                .addGap(0, 187, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitulo)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsuario)
                    .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalir)
                    .addComponent(btnIngresar))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {
        autenticarUsuario();
    }

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void autenticarUsuario() {
        String user = txtUsuario.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar usuario y contraseña.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Empleado emp = gestionPersonal.autenticar(user, pass);
        if (emp != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido(a) " + emp.getNombres() + "\nRol: " + emp.getRol(), "Acceso concedido", JOptionPane.INFORMATION_MESSAGE);
            new MenuPrincipalFrame(emp, gestionPersonal, gestionCanchas, gestionReservas, gestionJugadores, gestionServicios, gestionComprobantes).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas. Intente nuevamente.", "Acceso denegado", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText(""); txtUsuario.requestFocus();
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginFrame.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}

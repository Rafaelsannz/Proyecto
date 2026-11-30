package controlador;

import modelo.Administrador;
import modelo.Empleado;
import modelo.EncargadoCancha;
import modelo.Recepcionista;

public class GestionPersonal {
    private Empleado[] lista;
    private int cantidad;

    public GestionPersonal(int capacidad) {
        this.lista = new Empleado[capacidad];
        this.cantidad = 0;
    }

    public int getCantidad() { return cantidad; }

    public Empleado obtener(int index) {
        if (index >= 0 && index < cantidad) return lista[index];
        return null;
    }

    // 1. REGISTRAR (DNI unico y usuario unico - RF01)
    public boolean registrar(Empleado e) {
        if (e == null || cantidad >= lista.length) return false;
        if (buscarPorDni(e.getDni()) != null) return false;
        if (buscarPorUsuario(e.getUsuario()) != null) return false;

        lista[cantidad++] = e;
        return true;
    }

    // Crea el objeto de la subclase que corresponde al rol (polimorfismo)
    public static Empleado crearEmpleado(String rol, String dni, String nombres, String apellidos,
                                         String usuario, String password) {
        if (rol.equals("Administrador")) {
            return new Administrador(dni, nombres, apellidos, usuario, password);
        } else if (rol.equals("Recepcionista")) {
            return new Recepcionista(dni, nombres, apellidos, usuario, password);
        } else {
            return new EncargadoCancha(dni, nombres, apellidos, usuario, password);
        }
    }

    // 2. MODIFICAR (RF01) incluyendo el cambio de rol.
    // Un objeto no puede cambiar de clase, así que si el rol cambia se crea un objeto
    // de la nueva subclase con los mismos datos y se reemplaza en el arreglo.
    public boolean modificar(String dni, String nombres, String apellidos, String password, String rol) {
        int pos = buscarPosicion(dni);
        if (pos == -1) return false;
        Empleado e = lista[pos];

        // No se permite dejar al sistema sin ningún Administrador
        if (!rol.equals("Administrador") && esUltimoAdministrador(dni)) return false;

        String nuevaPass = (password != null && !password.trim().isEmpty()) ? password : e.getPassword();

        if (!e.getRol().equals(rol)) {
            lista[pos] = crearEmpleado(rol, e.getDni(), nombres, apellidos, e.getUsuario(), nuevaPass);
        } else {
            e.setNombres(nombres);
            e.setApellidos(apellidos);
            e.setPassword(nuevaPass);
        }
        return true;
    }

    // Sobrecarga: modificar sin cambiar el rol actual
    public boolean modificar(String dni, String nombres, String apellidos, String password) {
        Empleado e = buscarPorDni(dni);
        if (e == null) return false;
        return modificar(dni, nombres, apellidos, password, e.getRol());
    }

    // Verifica si el empleado es el único Administrador registrado
    public boolean esUltimoAdministrador(String dni) {
        Empleado e = buscarPorDni(dni);
        if (e == null || !(e instanceof Administrador)) return false;
        int admins = 0;
        for (int i = 0; i < cantidad; i++) {
            if (lista[i] instanceof Administrador) admins++;
        }
        return admins == 1;
    }

    private int buscarPosicion(String dni) {
        for (int i = 0; i < cantidad; i++) {
            if (lista[i].getDni().equalsIgnoreCase(dni)) return i;
        }
        return -1;
    }

    // 3. BUSCAR POR DNI
    public Empleado buscarPorDni(String dni) {
        for (int i = 0; i < cantidad; i++) {
            if (lista[i].getDni().equalsIgnoreCase(dni)) return lista[i];
        }
        return null;
    }

    // 4. BUSCAR POR USUARIO (Para Login)
    public Empleado buscarPorUsuario(String user) {
        for (int i = 0; i < cantidad; i++) {
            if (lista[i].getUsuario().equals(user)) return lista[i];
        }
        return null;
    }

    // 5. ELIMINAR CON DESPLAZAMIENTO HACIA LA IZQUIERDA
    public boolean eliminar(String dni) {
        if (esUltimoAdministrador(dni)) return false;   // siempre debe quedar un Administrador
        int pos = -1;
        for (int i = 0; i < cantidad; i++) {
            if (lista[i].getDni().equalsIgnoreCase(dni)) {
                pos = i;
                break;
            }
        }
        if (pos == -1) return false;

        for (int i = pos; i < cantidad - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[cantidad - 1] = null;
        cantidad--;
        return true;
    }

    // 6. LOGIN AUTENTICACIÓN (RF10)
    public Empleado autenticar(String user, String pass) {
        Empleado e = buscarPorUsuario(user);
        if (e != null && e.autenticar(user, pass)) {
            return e;
        }
        return null;
    }
}
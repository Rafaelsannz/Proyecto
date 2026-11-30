package controlador;

import modelo.Boleta;
import modelo.Comprobante;
import modelo.Factura;
import modelo.Reserva;

public class GestionComprobantes {
    private Comprobante[] lista;
    private int cantidad;
    private int correlativoBoleta;
    private int correlativoFactura;

    public GestionComprobantes(int capacidad) {
        this.lista = new Comprobante[capacidad];
        this.cantidad = 0;
        this.correlativoBoleta = 1;
        this.correlativoFactura = 1;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Comprobante obtener(int index) {
        if (index >= 0 && index < cantidad) {
            return lista[index];
        }
        return null;
    }

    public Comprobante buscarPorReserva(int numeroCorrelativo) {
        for (int i = 0; i < cantidad; i++) {
            if (lista[i].getReservaAsociada().getNumeroCorrelativo() == numeroCorrelativo) {
                return lista[i];
            }
        }
        return null;
    }

    // Solo se emite el comprobante cuando el Encargado ya finalizo el partido (RF06 y RF07).
    private boolean puedeFacturarse(Reserva r) {
        if (r == null) {
            return false;
        }
        if (!r.getEstado().equals("Finalizada")) {
            return false;
        }
        if (buscarPorReserva(r.getNumeroCorrelativo()) != null) {
            return false;
        }
        return cantidad < lista.length;
    }

    // Valida que el RUC tenga exactamente 11 numeros.
    public boolean validarRuc(String ruc) {
        if (ruc == null || ruc.length() != 11) {
            return false;
        }
        for (int i = 0; i < ruc.length(); i++) {
            if (ruc.charAt(i) < '0' || ruc.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }

    public Boleta emitirBoleta(Reserva r, String fecha, String dni, String nombre) {
        if (!puedeFacturarse(r)) {
            return null;
        }

        String serie = String.format("B001-%04d", correlativoBoleta);
        Boleta b = new Boleta(serie, r, fecha, dni, nombre);
        lista[cantidad] = b;
        cantidad++;
        correlativoBoleta++;
        return b;
    }

    public Factura emitirFactura(Reserva r, String fecha, String ruc, String razonSocial) {
        if (!puedeFacturarse(r)) {
            return null;
        }
        if (!validarRuc(ruc)) {
            return null;
        }
        if (razonSocial == null || razonSocial.trim().isEmpty()) {
            return null;
        }

        String serie = String.format("F001-%04d", correlativoFactura);
        Factura f = new Factura(serie, r, fecha, ruc, razonSocial.trim());
        lista[cantidad] = f;
        cantidad++;
        correlativoFactura++;
        return f;
    }

    public Comprobante buscarPorSerie(String serie) {
        for (int i = 0; i < cantidad; i++) {
            if (lista[i].getNumeroSerie().equalsIgnoreCase(serie)) {
                return lista[i];
            }
        }
        return null;
    }

    public void mostrarTodos() {
        for (int i = 0; i < cantidad; i++) {
            lista[i].imprimirDetalle();
        }
    }
}

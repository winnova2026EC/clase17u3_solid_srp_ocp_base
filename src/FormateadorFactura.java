import java.util.Locale;

public class FormateadorFactura {
    public String formatearResumen(Factura factura, PoliticaDescuento politica, double total) {
        return factura.getNumero() + " | " + factura.getCliente()
                + " | Politica: " + politica.getNombre() + " | Total: $" + String.format(Locale.US, "%.2f", total);
    }
}

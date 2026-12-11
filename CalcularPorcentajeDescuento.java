import javax.swing.JOptionPane;

public class CalcularPorcentajeDescuento {
    public static void main(String[] args) {
   
        String entradaTarifa = JOptionPane.showInputDialog(null, "Ingrese el precio de tarifa (precio original):", "Cálculo de Descuento", JOptionPane.QUESTION_MESSAGE);
        String entradaPagado = JOptionPane.showInputDialog(null, "Ingrese el precio finalmente pagado:", "Cálculo de Descuento", JOptionPane.QUESTION_MESSAGE);

       
        double precioTarifa = Double.parseDouble(entradaTarifa);
        double precioPagado = Double.parseDouble(entradaPagado);

        
        double montoDescontado = precioTarifa - precioPagado;
        double porcentajeDescuento = (montoDescontado / precioTarifa) * 100;

       
        String mensaje = "Resumen de la compra:\n"
      + "Precio de tarifa: $" + precioTarifa + "\n"
      + "Precio pagado: $" + precioPagado + "\n"
      + "Dinero ahorrado: $" + montoDescontado + "\n"
      + "Porcentaje descontado: " + porcentajeDescuento + "%";

       
        JOptionPane.showMessageDialog(null, mensaje, "Resultado del Descuento", JOptionPane.INFORMATION_MESSAGE);
    }
}

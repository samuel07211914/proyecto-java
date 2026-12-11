import javax.swing.JOptionPane;

public class CalcularIVADetallado {
    public static void main(String[] args) {
        
        final double PORCENTAJE_IVA = 0.19;


        String entradaPrecio = JOptionPane.showInputDialog(null, "Ingrese el precio base del artículo:", "Cálculo de IVA", JOptionPane.QUESTION_MESSAGE);
        
  
        double precioBase = Double.parseDouble(entradaPrecio);

      
        double valorIVA = precioBase * PORCENTAJE_IVA;
        double precioTotal = precioBase + valorIVA;

        String mensaje = "Detalle de la factura:\n"
        + "Precio base del artículo: $" + precioBase + "\n"
        + "Valor pagado por IVA (19%): $" + valorIVA + "\n"
        + "Precio total con IVA incluido: $" + precioTotal;

        
        JOptionPane.showMessageDialog(null, mensaje, "Resultado del Cálculo", JOptionPane.INFORMATION_MESSAGE);
    }
}

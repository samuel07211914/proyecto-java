import javax.swing.JOptionPane;

public class CalcularTotalArticulo {
    public static void main(String[] args) {
     
        String entradaValor = JOptionPane.showInputDialog(null, "Ingrese el valor por unidad del artículo:");
        String entradaCantidad = JOptionPane.showInputDialog(null, "Ingrese la cantidad de artículos a llevar:");
        
     
        double valorUnidad = Double.parseDouble(entradaValor);
        int cantidad = Integer.parseInt(entradaCantidad);

     
        double valorTotal = valorUnidad * cantidad;

        
        String mensaje = "Detalle de la compra:\n"
       + "Valor por unidad: $" + valorUnidad + "\n"
       + "Cantidad: " + cantidad + "\n"
       + "Valor total a pagar: $" + valorTotal;
                       
        JOptionPane.showMessageDialog(null, mensaje, "Total a Pagar", JOptionPane.INFORMATION_MESSAGE);
    }
}

import javax.swing.JOptionPane;

public class CentimetrosAPulgadas {
    public static void main(String[] args) {
       
        final double CM_POR_PULGADA = 2.54;

       
        String entrada = JOptionPane.showInputDialog(null, "Ingrese la medida en centímetros:");
        
      
        double centimetros = Double.parseDouble(entrada);

      
        double pulgadas = centimetros / CM_POR_PULGADA;

        
        String mensaje = "Resultado de la conversión:\n"
         + centimetros + " cm equivalen a " + pulgadas + " pulgadas.";
                       
        JOptionPane.showMessageDialog(null, mensaje, "Conversión de Medidas", JOptionPane.INFORMATION_MESSAGE);
    }
}

import javax.swing.JOptionPane;

public class CalcularCuadradoVentana  {
    public static void main(String[] args) {
        
        String entrada = JOptionPane.showInputDialog(null, "Ingrese el valor del lado del cuadrado:");
        
        
        double lado = Double.parseDouble(entrada);

        
        double perimetro = 4 * lado;
        double area = Math.pow(lado, 2);

        
        String mensaje = "Resultados del cuadrado:\n"
       + "Perímetro: " + perimetro + "\n"
       + "Área: " + area;
                       
        JOptionPane.showMessageDialog(null, mensaje, "Cálculo de Cuadrado", JOptionPane.INFORMATION_MESSAGE);
    }
}

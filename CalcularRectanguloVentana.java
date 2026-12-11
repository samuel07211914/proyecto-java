import javax.swing.JOptionPane;

public class CalcularRectanguloVentana {
    public static void main(String[] args) {
      
        String entradaA = JOptionPane.showInputDialog(null, "Ingrese el valor del lado 'a' (base):");
        String entradaB = JOptionPane.showInputDialog(null, "Ingrese el valor del lado 'b' (altura):");
        
        
        double ladoA = Double.parseDouble(entradaA);
        double ladoB = Double.parseDouble(entradaB);

      
        double perimetro = (2 * ladoA) + (2 * ladoB);
        double area = ladoA * ladoB;

        String mensaje = "Resultados del rectángulo:\n"
        + "Perímetro: " + perimetro + "\n"
        + "Área: " + area;
                       
        JOptionPane.showMessageDialog(null, mensaje, "Cálculo de Rectángulo", JOptionPane.INFORMATION_MESSAGE);
    }
}

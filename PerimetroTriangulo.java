import javax.swing.JOptionPane;

public class PerimetroTriangulo {
    public static void main(String[] args) {
      
        String entradaLado1 = JOptionPane.showInputDialog(null, "Ingrese la longitud del primer lado del triángulo:", "Perímetro del Triángulo", JOptionPane.QUESTION_MESSAGE);
        String entradaLado2 = JOptionPane.showInputDialog(null, "Ingrese la longitud del segundo lado del triángulo:", "Perímetro del Triángulo", JOptionPane.QUESTION_MESSAGE);
        String entradaLado3 = JOptionPane.showInputDialog(null, "Ingrese la longitud del tercer lado del triángulo:", "Perímetro del Triángulo", JOptionPane.QUESTION_MESSAGE);

   
        double lado1 = Double.parseDouble(entradaLado1);
        double lado2 = Double.parseDouble(entradaLado2);
        double lado3 = Double.parseDouble(entradaLado3);

        
        double perimetro = lado1 + lado2 + lado3;

  
        String mensaje = "Resumen de medidas del triángulo:\n"
       + "Lado 1: " + lado1 + "\n"
       + "Lado 2: " + lado2 + "\n"
       + "Lado 3: " + lado3 + "\n"
       + "Perímetro total: " + perimetro;
        
        JOptionPane.showMessageDialog(null, mensaje, "Resultado del Cálculo", JOptionPane.INFORMATION_MESSAGE);
    }
}

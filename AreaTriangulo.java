import javax.swing.JOptionPane;

public class AreaTriangulo {
    public static void main(String[] args) {
       
        String entradaBase = JOptionPane.showInputDialog(null, "Ingrese el valor de la base del triángulo:", "Área del Triángulo", JOptionPane.QUESTION_MESSAGE);
        String entradaAltura = JOptionPane.showInputDialog(null, "Ingrese el valor de la altura del triángulo:", "Área del Triángulo", JOptionPane.QUESTION_MESSAGE);


        double base = Double.parseDouble(entradaBase);
        double altura = Double.parseDouble(entradaAltura);

        // Procesamiento (Fórmula: A = (b * h) / 2)
        double area = (base * altura) / 2.0;

        // Preparar el mensaje de salida con el desglose completo
        String mensaje = "Resumen de medidas del triángulo:\n"
                       + "Base ingresada: " + base + "\n"
                       + "Altura ingresada: " + altura + "\n"
                       + "Área total: " + area;

        // Salida de resultados en una ventana emergente
        JOptionPane.showMessageDialog(null, mensaje, "Resultado del Cálculo", JOptionPane.INFORMATION_MESSAGE);
    }
}

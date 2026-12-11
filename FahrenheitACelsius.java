import javax.swing.JOptionPane;

public class FahrenheitACelsius {
    public static void main(String[] args) {
        
        String entradaFahrenheit = JOptionPane.showInputDialog(null, "Ingrese la temperatura en grados Fahrenheit (°F):", "Conversión de Temperatura", JOptionPane.QUESTION_MESSAGE);

        
        double fahrenheit = Double.parseDouble(entradaFahrenheit);

       
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;

        
        String mensaje = "Resultado de la conversión:\n"
        + "Temperatura ingresada: " + fahrenheit + " °F\n"
        + "Equivalencia en Celsius: " + celsius + " °C";

        
        JOptionPane.showMessageDialog(null, mensaje, "Resultado de Conversión", JOptionPane.INFORMATION_MESSAGE);
    }
}

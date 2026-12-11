import javax.swing.JOptionPane;

public class CelsiusAFahrenheit {
    public static void main(String[] args) {
    
        String entradaCelsius = JOptionPane.showInputDialog(null, "Ingrese la temperatura en grados Celsius (°C):", "Conversión de Temperatura", JOptionPane.QUESTION_MESSAGE);

   
        double celsius = Double.parseDouble(entradaCelsius);

     
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;


        String mensaje = "Resultado de la conversión:\n"
        + "Temperatura ingresada: " + celsius + " °C\n"
        + "Equivalencia en Fahrenheit: " + fahrenheit + " °F";

       
        JOptionPane.showMessageDialog(null, mensaje, "Resultado de Conversión", JOptionPane.INFORMATION_MESSAGE);
    }
}


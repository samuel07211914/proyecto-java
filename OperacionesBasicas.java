import javax.swing.JOptionPane;

public class OperacionesBasicas {
    public static void main(String[] args) {
        
        String entrada1 = JOptionPane.showInputDialog(null, "Ingrese el primer número entero:");
        String entrada2 = JOptionPane.showInputDialog(null, "Ingrese el segundo número entero:");
        
    
        int num1= Integer.parseInt(entrada1);
        int num2= Integer.parseInt(entrada2);

      
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        
       
        String mensaje = "Resultados para " + num1 + " y " + num2 + ":\n"
       + "Suma: " + suma + "\n"
       + "Resta: " + resta + "\n"
       + "Multiplicación: " + multiplicacion + "\n";

      
        if (num2 != 0) {
            double division = (double) num1 / num2;
            int resto = num1 % num2;
            mensaje += "División: " + division + "\n"
                     + "Resto (módulo): " + resto;
        } else {
            mensaje += "División: No se puede dividir entre cero\n"
                     + "Resto (módulo): No disponible";
        }
                       
       
        JOptionPane.showMessageDialog(null, mensaje, "Operaciones Básicas", JOptionPane.INFORMATION_MESSAGE);
    }
}

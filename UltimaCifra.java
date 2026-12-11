import javax.swing.JOptionPane;

public class UltimaCifra {
    public static void main(String[] args) {
      
        String entrada = JOptionPane.showInputDialog(null, "Ingrese un número entero:");
        
       
        int numero = Integer.parseInt(entrada);

       
        int ultimaCifra = Math.abs(numero % 10);

        String mensaje = "Número ingresado: " + numero + "\n"
        + "La última cifra es: " + ultimaCifra;
                       
        JOptionPane.showMessageDialog(null, mensaje, "Última Cifra", JOptionPane.INFORMATION_MESSAGE);
    }
}

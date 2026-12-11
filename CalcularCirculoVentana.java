import javax.swing.JOptionPane;

public class CalcularCirculoVentana {
    public static void main(String[] args) {
        
        String entradaRadio = JOptionPane.showInputDialog(null, "Ingrese el valor del radio del círculo:");
        
       
        double radio = Double.parseDouble(entradaRadio);

       
        double area = Math.PI * Math.pow(radio, 2);

       
        String mensaje = "Resultados del círculo:\n"
        + "Radio ingresado: " + radio + "\n"
        + "Área: " + area;
                        
        JOptionPane.showMessageDialog(null, mensaje, "Cálculo de Círculo", JOptionPane.INFORMATION_MESSAGE);
    }
}

import javax.swing.JOptionPane;

public class MillasMarinasAMetros {
    public static void main(String[] args) {

        final double METROS_POR_MILLA_MARINA = 1852.0;


        String entradaMillas = JOptionPane.showInputDialog(null, "Ingrese la distancia en millas marinas:", "Conversión de Distancias", JOptionPane.QUESTION_MESSAGE);


        double millasMarinas = Double.parseDouble(entradaMillas);

      
        double metros = millasMarinas * METROS_POR_MILLA_MARINA;

        
        String mensaje = "Resultado de la conversión:\n"
        + "Distancia ingresada: " + millasMarinas + " millas marinas\n"
        + "Equivalencia en metros: " + metros + " m";

     
        JOptionPane.showMessageDialog(null, mensaje, "Resultado de Conversión", JOptionPane.INFORMATION_MESSAGE);
    }
}

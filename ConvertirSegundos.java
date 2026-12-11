import javax.swing.JOptionPane;

public class ConvertirSegundos {
    public static void main(String[] args) {
        
        String entrada= JOptionPane.showInputDialog(null, "Ingrese el tiempo total en segundos:");
        
       
        int totalSegundos = Integer.parseInt(entrada);

    
        int horas = totalSegundos / 3600;
        int segundosRestantes = totalSegundos % 3600;
        int minutos = segundosRestantes / 60;
        int segundos = segundosRestantes % 60;

     
        String mensaje = "Equivalencia de " + totalSegundos + " segundos:\n"
       + "Horas: " + horas + "\n"
       + "Minutos: " + minutos + "\n"
       + "Segundos: " + segundos;
                       
        JOptionPane.showMessageDialog(null, mensaje, "Conversión de Tiempo", JOptionPane.INFORMATION_MESSAGE);
    }
}

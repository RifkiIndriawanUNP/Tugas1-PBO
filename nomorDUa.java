import javax.swing.JOptionPane;

public class nomorDUa {
    public static void main(String[] args) {
        
        // Menampilkan input dialog
        String belajar = JOptionPane.showInputDialog(
                null,
                "Anda sedang belajar apa?"
        );

        // Menampilkan message dialog
        JOptionPane.showMessageDialog(
                null,
                "Belajar " + belajar + " sangat mudah"
        );
    }
}

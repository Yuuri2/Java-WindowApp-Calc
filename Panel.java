import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;

public class Panel extends JPanel {
    // Nie musiałem robić specjalnej klasy z tego, ale
    // przez to klasa Window jest bardziej przejrzysta więc się na to zdecydowałem
    // bo zakładam że program może zostać rozszerzony, w razie potrzeby
    Panel(int width, int height, int color){
        this.setPreferredSize(new Dimension(width,height));
        this.setBackground(new Color(color));
    }
}
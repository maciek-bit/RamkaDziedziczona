import javax.swing.*;

class RamkaGlowna extends JFrame{
    public RamkaGlowna() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Ramka główna");
        setSize(800,600);
        setLocationRelativeTo(null);
    }
}

public class RamkaDziedziczona {
    public static void main(String[] args) {
        RamkaGlowna ramkaGlowna = new RamkaGlowna();
        ramkaGlowna.setVisible(true);
    }
}
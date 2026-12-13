import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        ReservationFrame frame = new ReservationFrame();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

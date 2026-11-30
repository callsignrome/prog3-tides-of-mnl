import javax.swing.SwingUtilities;
import gui.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameFrame frame = new GameFrame();
            TitlePanel title = new TitlePanel();
            MenuPanel menu = new MenuPanel();
            GamePanel gameScreen = new GamePanel();
            EndPanel endScreen = new EndPanel();

            frame.setScreen(title, menu, gameScreen, endScreen);
            new GameController(frame, title, menu, gameScreen, endScreen);
        });
    }
}

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import javax.swing.*;

//game
public class PacMan extends JPanel {
    
    int rowCount = 21;
        private int columnCount = 19;
        private int tileSize = 32;
        private int bordWidth = columnCount * tileSize;
        private int bordHeight = rowCount * tileSize;

        private Image wallImage;
        private Image blueghost;
        private Image orangeghost;
        private Image pinkghost;
        private Image redghost;

        private Image pacmanup;
        private Image packmandown;
        private Image packmanright;
        private Image packmanleft;

    public PacMan() {
        setPreferredSize(new Dimension(bordWidth, bordHeight));
        setBackground(Color.GRAY);

        //load Images
        wallImage = new ImageIcon(getClass().getResource("./wall.png")).getImage();
        blueghost = new ImageIcon(getClass().getResource("./blueGhost.png")).getImage();
        orangeghost = new ImageIcon(getClass().getResource("./orangeGhost.png")).getImage();
        pinkghost = new ImageIcon(getClass().getResource("./pinkGhost.png")).getImage();
        redghost = new ImageIcon(getClass().getResource("./redGhost.png")).getImage();

        pacmanup = new ImageIcon(getClass().getResource("./packmanUp.png")).getImage();
        packmandown = new ImageIcon(getClass().getResource("./packmanDown.png")).getImage();
        packmanleft = new ImageIcon(getClass().getResource("./packmanLeft.png")).getImage();
        packmanright = new ImageIcon(getClass().getResource("./packmanRight.png")).getImage();
        

    }

        
}

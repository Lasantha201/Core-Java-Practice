import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import javax.swing.*;


public class PacMan extends JPanel {

    class Block{
        int x;
        int y;
        int width;
        int height;
        Image image;

        int startX;
        int startY;

        Block(Image image, int x, int y, int height, int width){

            this.image = image;
            this.y = y;
            this.x = x;
            this.width = width;
            this.height = height;
            this.startX = x;
            this.startY = y;
    }


    }

    


    
        private int rowCount = 21;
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

        //X = wall, O = skip, P = pac man, ' ' = food
    //Ghosts: b = blue, o = orange, p = pink, r = red
    private String[] tileMap = {
        "XXXXXXXXXXXXXXXXXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X                 X",
        "X XX X XXXXX X XX X",
        "X    X       X    X",
        "XXXX XXXX XXXX XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXrXX X XXXX",
        "O       bpo       O",
        "XXXX X XXXXX X XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXXXX X XXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X  X     P     X  X",
        "XX X X XXXXX X X XX",
        "X    X   X   X    X",
        "X XXXXXX X XXXXXX X",
        "X                 X",
        "XXXXXXXXXXXXXXXXXXX" 
    };


        HashSet<Block> walls;
        HashSet<Block> foods;
        HashSet<Block> ghosts;
        Block pacman;

    public PacMan() {
        setPreferredSize(new Dimension(bordWidth, bordHeight));
        setBackground(Color.BLACK);

        //load Images
        wallImage = new ImageIcon(getClass().getResource("./wall.png")).getImage();
        blueghost = new ImageIcon(getClass().getResource("./blueGhost.png")).getImage();
        orangeghost = new ImageIcon(getClass().getResource("./orangeGhost.png")).getImage();
        pinkghost = new ImageIcon(getClass().getResource("./pinkGhost.png")).getImage();
        redghost = new ImageIcon(getClass().getResource("./redGhost.png")).getImage();

        pacmanup = new ImageIcon(getClass().getResource("./pacmanUp.png")).getImage();
        packmandown = new ImageIcon(getClass().getResource("./pacmanDown.png")).getImage();
        packmanleft = new ImageIcon(getClass().getResource("./pacmanLeft.png")).getImage();
        packmanright = new ImageIcon(getClass().getResource("./pacmanRight.png")).getImage();



        loadMap();
      


    }

    public void loadMap(){

        walls = new HashSet<Block>();
        foods = new HashSet<Block>();
        ghosts = new HashSet<Block>();


        for (int r=0; r < rowCount; r++){
            for(int c = 0; c< columnCount; c++ ){

                String row = tileMap[r];
                char tileMapChar  = row.charAt(c);

                int x = c * tileSize;
                int y = r * tileSize;

                if(tileMapChar == 'X'){
                    Block wall = new Block(wallImage, x, y, tileSize, tileSize );
                    walls.add(wall);

                }else if(tileMapChar == 'b'){
                    Block ghost = new Block (blueghost, x, y, tileSize, tileSize);
                    ghosts.add(ghost);

                }else if(tileMapChar == 'o'){
                    Block ghost = new Block(orangeghost, x, y, tileSize, tileSize);
                    ghosts.add(ghost);
                    
                }else if(tileMapChar == 'p'){
                    Block ghost = new Block(pinkghost, x, y, tileSize, tileSize);
                    ghosts.add(ghost);
                    
                }else if(tileMapChar == 'r'){
                    Block ghost = new Block(redghost, x, y, tileSize, tileSize);
                    ghosts.add(ghost);
                    
                }else if(tileMapChar == 'P'){
                    pacman = new Block(packmanright, x, y, tileSize, tileSize);
   
                }else if(tileMapChar == ' '){
                    Block food = new Block(null, x +14, y + 14, 4, 4);
                    foods.add(food);
                }
                
            }
        }

    }

    public void paintComponent(Graphics g){

        super.paintComponent(g);
        draw(g);


    }

    public void draw(Graphics g){

        g.drawImage(pacman.image,pacman.x, pacman.y, pacman.width, pacman.height, null);

        for(Block ghost : ghosts){
            g.drawImage(ghost.image, ghost.x, ghost.y, ghost.height, ghost.width, null);
        }

        for(Block wall : walls){
            g.drawImage(wall.image, wall.x, wall.y, wall.height, wall.width, null);
        }

        g.setColor(Color.GRAY);
        for(Block food : foods){
            g.fillRect(food.x, food.y, food.width, food.height);
        }


    }



        
}

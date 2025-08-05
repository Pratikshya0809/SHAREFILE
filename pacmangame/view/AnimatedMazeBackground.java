package pacmangame.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

/**
 * Animated background panel for registration page featuring a maze with Pac-Man and ghosts
 */
public class AnimatedMazeBackground extends JPanel {
    
    // Maze layout (simplified version of the game maze)
    private static final int[][] MAZE_LAYOUT = {
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 0, 1},
        {1, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 0, 0, 1},
        {1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1},
        {1, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 1, 1},
        {1, 1, 1, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 1, 1, 1},
        {0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0},
        {1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1},
        {1, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 1, 1},
        {1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 1},
        {1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1},
        {1, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 1},
        {1, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };
    
    private static final int MAZE_ROWS = MAZE_LAYOUT.length;
    private static final int MAZE_COLS = MAZE_LAYOUT[0].length;
    
    // Animation entities
    private PacmanEntity pacman;
    private List<GhostEntity> ghosts;
    private Timer animationTimer;
    private Random random;
    
    // Drawing parameters
    private int cellSize;
    private int xOffset, yOffset;
    
    public AnimatedMazeBackground() {
        setOpaque(false);
        random = new Random();
        
        // Initialize entities
        initializeEntities();
        
        // Start animation timer
        animationTimer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateAnimation();
                repaint();
            }
        });
        animationTimer.start();
    }
    
    private void initializeEntities() {
        // Find valid starting positions (not walls)
        List<Point> validPositions = new ArrayList<>();
        for (int row = 0; row < MAZE_ROWS; row++) {
            for (int col = 0; col < MAZE_COLS; col++) {
                if (MAZE_LAYOUT[row][col] == 0) {
                    validPositions.add(new Point(col, row));
                }
            }
        }
        
        // Initialize Pac-Man at a random valid position
        Point pacmanPos = validPositions.get(random.nextInt(validPositions.size()));
        pacman = new PacmanEntity(pacmanPos.x, pacmanPos.y);
        
        // Initialize 4 ghosts at different positions
        ghosts = new ArrayList<>();
        Color[] ghostColors = {Color.RED, Color.PINK, Color.CYAN, Color.ORANGE};
        
        for (int i = 0; i < 4; i++) {
            Point ghostPos;
            boolean validPosition;
            do {
                ghostPos = validPositions.get(random.nextInt(validPositions.size()));
                validPosition = !ghostPos.equals(pacmanPos);
                
                // Check if position conflicts with existing ghosts
                for (GhostEntity existingGhost : ghosts) {
                    if (existingGhost.getPosition().equals(ghostPos)) {
                        validPosition = false;
                        break;
                    }
                }
            } while (!validPosition);
            
            ghosts.add(new GhostEntity(ghostPos.x, ghostPos.y, ghostColors[i]));
        }
    }
    
    private void updateAnimation() {
        // Update Pac-Man
        pacman.update();
        
        // Update ghosts
        for (GhostEntity ghost : ghosts) {
            ghost.update();
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Fill the entire background with sky blue
        g2d.setColor(new Color(135, 206, 235)); // Sky blue
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        // Calculate dimensions
        calculateDimensions();
        
        // Draw maze background (no longer semi-transparent black, just draw walls)
        drawMaze(g2d);
        
        // Draw entities
        drawEntities(g2d);
    }
    
    private void calculateDimensions() {
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        
        // Calculate cell size to fill the entire window (may distort aspect ratio)
        int cellWidth = panelWidth / MAZE_COLS;
        int cellHeight = panelHeight / MAZE_ROWS;
        cellSize = Math.max(cellWidth, cellHeight);
        
        // No offset, maze starts at (0,0)
        xOffset = 0;
        yOffset = 0;
    }
    
    private void drawMaze(Graphics2D g2d) {
        // Draw walls only (no black background)
        g2d.setColor(new Color(0, 0, 139, 200)); // Semi-transparent dark blue for walls
        for (int row = 0; row < MAZE_ROWS; row++) {
            for (int col = 0; col < MAZE_COLS; col++) {
                if (MAZE_LAYOUT[row][col] == 1) {
                    g2d.fillRect(xOffset + col * cellSize, yOffset + row * cellSize, cellSize, cellSize);
                }
            }
        }
    }
    
    private void drawEntities(Graphics2D g2d) {
        // Draw Pac-Man
        Point pacmanPixel = getPixelCoordinates(pacman.getPosition().x, pacman.getPosition().y);
        drawPacman(g2d, pacmanPixel.x, pacmanPixel.y, pacman.getDirection());
        
        // Draw ghosts
        for (GhostEntity ghost : ghosts) {
            Point ghostPixel = getPixelCoordinates(ghost.getPosition().x, ghost.getPosition().y);
            drawGhost(g2d, ghostPixel.x, ghostPixel.y, ghost.getColor(), ghost.getDirection());
        }
    }
    
    private void drawPacman(Graphics2D g2d, int x, int y, Direction direction) {
        g2d.setColor(Color.YELLOW);
        int size = cellSize / 2;
        
        // Draw Pac-Man as a filled circle with a mouth
        g2d.fillOval(x - size/2, y - size/2, size, size);
        
        // Draw mouth (black triangle)
        g2d.setColor(new Color(0, 0, 0, 180));
        int[] xPoints = new int[3];
        int[] yPoints = new int[3];
        
        switch (direction) {
            case RIGHT:
                xPoints = new int[]{x + size/4, x + size/2, x + size/4};
                yPoints = new int[]{y - size/4, y, y + size/4};
                break;
            case LEFT:
                xPoints = new int[]{x - size/4, x - size/2, x - size/4};
                yPoints = new int[]{y - size/4, y, y + size/4};
                break;
            case UP:
                xPoints = new int[]{x - size/4, x, x + size/4};
                yPoints = new int[]{y - size/4, y - size/2, y - size/4};
                break;
            case DOWN:
                xPoints = new int[]{x - size/4, x, x + size/4};
                yPoints = new int[]{y + size/4, y + size/2, y + size/4};
                break;
        }
        
        g2d.fillPolygon(xPoints, yPoints, 3);
    }
    
    private void drawGhost(Graphics2D g2d, int x, int y, Color color, Direction direction) {
        int size = cellSize / 2;
        
        // Draw ghost body
        g2d.setColor(color);
        g2d.fillOval(x - size/2, y - size/2, size, size);
        
        // Draw ghost eyes
        g2d.setColor(Color.WHITE);
        int eyeSize = size / 6;
        g2d.fillOval(x - size/4 - eyeSize/2, y - size/4 - eyeSize/2, eyeSize, eyeSize);
        g2d.fillOval(x + size/4 - eyeSize/2, y - size/4 - eyeSize/2, eyeSize, eyeSize);
        
        // Draw pupils
        g2d.setColor(Color.BLACK);
        int pupilSize = eyeSize / 2;
        g2d.fillOval(x - size/4 - pupilSize/2, y - size/4 - pupilSize/2, pupilSize, pupilSize);
        g2d.fillOval(x + size/4 - pupilSize/2, y - size/4 - pupilSize/2, pupilSize, pupilSize);
    }
    
    private Point getPixelCoordinates(int col, int row) {
        int x = xOffset + col * cellSize + cellSize / 2;
        int y = yOffset + row * cellSize + cellSize / 2;
        return new Point(x, y);
    }
    
    public void stopAnimation() {
        if (animationTimer != null) {
            animationTimer.stop();
        }
    }
    
    // Inner classes for animation entities
    private enum Direction { UP, DOWN, LEFT, RIGHT }
    
    private class PacmanEntity {
        private Point position;
        private Direction direction;
        private int moveCounter = 0;
        
        public PacmanEntity(int col, int row) {
            this.position = new Point(col, row);
            this.direction = Direction.RIGHT;
        }
        
        public void update() {
            moveCounter++;
            if (moveCounter >= 10) { // Change direction every 10 frames
                changeDirection();
                moveCounter = 0;
            }
            
            // Try to move in current direction
            Point newPos = getNextPosition();
            if (isValidPosition(newPos)) {
                position = newPos;
            } else {
                changeDirection();
            }
        }
        
        private void changeDirection() {
            Direction[] directions = Direction.values();
            direction = directions[random.nextInt(directions.length)];
        }
        
        private Point getNextPosition() {
            Point newPos = new Point(position);
            switch (direction) {
                case UP: newPos.y--; break;
                case DOWN: newPos.y++; break;
                case LEFT: newPos.x--; break;
                case RIGHT: newPos.x++; break;
            }
            return newPos;
        }
        
        private boolean isValidPosition(Point pos) {
            return pos.x >= 0 && pos.x < MAZE_COLS && 
                   pos.y >= 0 && pos.y < MAZE_ROWS && 
                   MAZE_LAYOUT[pos.y][pos.x] == 0;
        }
        
        public Point getPosition() { return position; }
        public Direction getDirection() { return direction; }
    }
    
    private class GhostEntity {
        private Point position;
        private Direction direction;
        private Color color;
        private int moveCounter = 0;
        
        public GhostEntity(int col, int row, Color color) {
            this.position = new Point(col, row);
            this.color = color;
            this.direction = Direction.values()[random.nextInt(Direction.values().length)];
        }
        
        public void update() {
            moveCounter++;
            if (moveCounter >= 8) { // Ghosts move slightly faster than Pac-Man
                changeDirection();
                moveCounter = 0;
            }
            
            // Try to move in current direction
            Point newPos = getNextPosition();
            if (isValidPosition(newPos)) {
                position = newPos;
            } else {
                changeDirection();
            }
        }
        
        private void changeDirection() {
            Direction[] directions = Direction.values();
            direction = directions[random.nextInt(directions.length)];
        }
        
        private Point getNextPosition() {
            Point newPos = new Point(position);
            switch (direction) {
                case UP: newPos.y--; break;
                case DOWN: newPos.y++; break;
                case LEFT: newPos.x--; break;
                case RIGHT: newPos.x++; break;
            }
            return newPos;
        }
        
        private boolean isValidPosition(Point pos) {
            return pos.x >= 0 && pos.x < MAZE_COLS && 
                   pos.y >= 0 && pos.y < MAZE_ROWS && 
                   MAZE_LAYOUT[pos.y][pos.x] == 0;
        }
        
        public Point getPosition() { return position; }
        public Direction getDirection() { return direction; }
        public Color getColor() { return color; }
    }
} 
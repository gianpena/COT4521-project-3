
import GeometricObjects.Point;
import GeometricObjects.Polygon;
import GeometricObjects.Vector;
import java.awt.Color;
import javax.swing.*;

/**
 * Illustrates using arrows keys and moving monsters.
 */
public class Project03_01
{
    private static final int ROOM_WIDTH = 500;
    private static final int ROOM_HEIGHT = 500;
    private static final int MONSTER_COUNT = 16;
    private static final int MONSTER_SIZE = 20;
    private static final int MONSTER_MARGIN = 15;
    private static final int MONSTER_SPACING = 30;
    private static final int DELAY = 20;
    private static final double MOVE_STEP = 2;

    private Polygon player;
    private Polygon[] monsters;
    private Vector[] monsterDirections;
    private FrameDisplay frame;
    private Timer timer;

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(Project03_01::new);
    }
    
    public Project03_01()
    {
        double playerX = MONSTER_MARGIN;
        double playerY = ROOM_HEIGHT - MONSTER_MARGIN - MONSTER_SIZE;
        Point[] pointList = new Point[] {
            new Point(playerX, playerY),
            new Point(playerX + MONSTER_SIZE, playerY),
            new Point(playerX + MONSTER_SIZE, playerY + MONSTER_SIZE),
            new Point(playerX, playerY + MONSTER_SIZE)
        };
        
        player = new Polygon(pointList);
        player.setInteriorColor(Color.CYAN);

        monsters = createMonsters();
        monsterDirections = createMonsterDirections();
                                
        //graphing
        frame = new FrameDisplay(player, monsters);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        timer = new Timer(DELAY, e -> step());
        timer.start();
    }

    private Polygon[] createMonsters() {
        Polygon[] list = new Polygon[MONSTER_COUNT];
        for (int i = 0; i < MONSTER_COUNT; i++) {
            double x = MONSTER_MARGIN + i * MONSTER_SPACING;
            double y = MONSTER_MARGIN + i * MONSTER_SPACING;

            Point[] vertices = new Point[] {
                new Point(x, y),
                new Point(x + MONSTER_SIZE, y),
                new Point(x + MONSTER_SIZE, y + MONSTER_SIZE),
                new Point(x, y + MONSTER_SIZE)
            };

            list[i] = new Polygon(vertices);
            list[i].setInteriorColor(Color.BLUE);
        }
        return list;
    }

    private Vector[] createMonsterDirections() {
        Vector[] directions = new Vector[MONSTER_COUNT];
        for (int i = 0; i < MONSTER_COUNT; i++) {
            if (i % 2 == 0) {
                directions[i] = new Vector(MOVE_STEP, 0);
            } else {
                directions[i] = new Vector(0, MOVE_STEP);
            }
        }
        return directions;
    }

    private void step() {
        moveMonsters();
        frame.repaint();

        if (hitPlayer()) {
            timer.stop();
            System.exit(0);
        }
    }

    private boolean hitPlayer() {
        for (Polygon monster : monsters) {
            if (monster.intersect(player)) {
                return true;
            }
        }
        return false;
    }

    void moveMonsters() {
        for (int i = 0; i < monsters.length; i++) {
            Vector dir = monsterDirections[i];
            monsters[i].translate(dir);

            if (hitRoomWall(monsters[i])) {
                monsters[i].translate(dir.neg());
                monsterDirections[i] = dir.neg();
                continue;
            }

            for (int j = 0; j < monsters.length; j++) {
                if (i != j && monsters[i].intersect(monsters[j])) {
                    monsters[i].translate(dir.neg());
                    monsterDirections[i] = dir.neg();
                    monsterDirections[j] = monsterDirections[j].neg();
                    break;
                }
            }
        }
    }

    private boolean hitRoomWall(Polygon monster) {
        return monster.smallestX() < 0
            || monster.greatestX() > ROOM_WIDTH
            || monster.smallestY() < 0
            || monster.greatestY() > ROOM_HEIGHT;
    }
}

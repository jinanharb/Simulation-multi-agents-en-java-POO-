import java.awt.Point;

public class Balls {
    private Point[] balls;
    private Point[] initialPositions;
    private int[][] velocities; // [i][0] = vx, [i][1] = vy

    public Balls() {
        balls = new Point[3];
        velocities = new int[3][2]; 

        // Initial positions
        balls[0] = new Point(100, 100);
        balls[1] = new Point(200, 150);
        balls[2] = new Point(300, 200);

        // Initial velocities
        velocities[0][0] = 10; velocities[0][1] = 8;
        velocities[1][0] = 7;  velocities[1][1] = 9;
        velocities[2][0] = 9;  velocities[2][1] = 6;

        // Save initial positions for reInit()
        initialPositions = new Point[balls.length];
        for (int i = 0; i < balls.length; i++) {
            initialPositions[i] = new Point(balls[i]);
        }
    }

    // Move all balls by (dx, dy)
    public void translate(int dx, int dy) 
    {
        for (Point ball : balls) 
        {
            ball.translate(dx, dy);
        }
    }

    // Move and bounce off borders
    public void moveWithBounce(int width, int height) 
    {
        for (int i = 0; i < balls.length; i++) 
        {
            Point p = balls[i];

            // Update position
            p.translate(velocities[i][0], velocities[i][1]);

            // Bounce horizontally
            if (p.x < 0 || p.x > width) 
            {
                velocities[i][0] *= -1;
                p.x = Math.max(0, Math.min(p.x, width)); // keep inside window
            }

            // Bounce vertically
            if (p.y < 0 || p.y > height) 
            {
                velocities[i][1] *= -1;
                p.y = Math.max(0, Math.min(p.y, height));
            }
        }
    }

    // Reset to initial positions
    public void reInit() 
    {
        for (int i = 0; i < balls.length; i++) 
        {
            balls[i].setLocation(initialPositions[i]);
        }
    }

    @Override
    public String toString() 
    {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < balls.length; i++) 
        {
            sb.append(balls[i]);
            if (i < balls.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // Accessor for drawing
    public Point[] getBalls() 
    {
        return balls;
    }
}

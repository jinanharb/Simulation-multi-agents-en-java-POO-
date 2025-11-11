import gui.GUISimulator;
import gui.Simulable;
import gui.Oval;
import java.awt.Color;
import java.awt.Point;

public class BallsSimulator implements Simulable 
{
    private Balls balls;
    private GUISimulator gui;
    private int width, height;

    public BallsSimulator(GUISimulator gui) 
    {
        this.gui = gui;
        this.width = 500;  // same as GUI window size
        this.height = 500;
        this.balls = new Balls();
        drawBalls(); // draw initial state
    }

    // Draw all balls in the GUI
    private void drawBalls() 
    {
        gui.reset(); // clear window
        for (Point p : balls.getBalls()) 
        {
            gui.addGraphicalElement(
                new Oval(p.x, p.y, Color.RED, Color.RED, 20)
            );
        }
    }

    @Override
    public void next() 
    {
        // Move balls and redraw
        balls.moveWithBounce(width, height);
        System.out.println(balls);
        drawBalls();
    }

    @Override
    public void restart() 
    {
        // Reset to initial positions and redraw
        balls.reInit();
        System.out.println(balls);
        drawBalls();
    }
}

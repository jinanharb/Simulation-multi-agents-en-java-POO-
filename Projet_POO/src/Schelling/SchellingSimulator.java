import gui.GUISimulator;
import gui.Simulable;
import gui.Rectangle;
import gui.Text;
import java.awt.Color;


public class SchellingSimulator implements Simulable 
{
    private GUISimulator gui;
    private SchellingGrid grid;
    private SchellingGrid initialGrid; // Store initial state for restart
    private int generation;
    private static final int GRID_WIDTH = 50;
    private static final int GRID_HEIGHT = 50;
    private static final int NUM_COLORS = 3;
    private static final int THRESHOLD = 2; // K = 2
    private static final double VACANT_RATE = 0.3;
    
    // Color scheme for visualization
    private static final Color[] COLORS = 
    {
        Color.WHITE,                    // 0: Vacant
        new Color(59, 130, 246),        // 1: Blue family
        new Color(239, 68, 68),         // 2: Red family
        new Color(16, 185, 129)         // 3: Green family
    };
    
    public SchellingSimulator(GUISimulator gui) 
    {
        this.gui = gui;
        this.generation = 0;
        this.grid = new SchellingGrid(GRID_WIDTH, GRID_HEIGHT, NUM_COLORS, THRESHOLD, VACANT_RATE);
        // Draw initial state
        draw();
    }
    
    @Override
    public void next() 
    {
        // Execute one simulation step
        grid.simulateStep();
        generation++;
        draw();
    }
    
    @Override
    public void restart() 
    {
        // Reset the simulation
        this.generation = 0;
        this.grid = new SchellingGrid(GRID_WIDTH, GRID_HEIGHT, NUM_COLORS, THRESHOLD, VACANT_RATE);
        draw();
    }
    
    // ============================================
    // DRAWING METHOD
    // ============================================
    // Visualizes the grid on the GUI
    private void draw() 
    {
        gui.reset();
        
        int windowWidth = gui.getPanelWidth();
        int windowHeight = gui.getPanelHeight();
        
        // Reserve space for text at top
        int textHeight = 30;
        int gridArea = windowHeight - textHeight;
        
        int cellWidth = windowWidth / grid.getWidth();
        int cellHeight = gridArea / grid.getHeight();
        
        // Draw each cell
        for (int i = 0; i < grid.getHeight(); i++) 
        {
            for (int j = 0; j < grid.getWidth(); j++) 
            {
                int color = grid.getCell(i, j).getColor();
                Color cellColor = COLORS[color];
                
                int x = j * cellWidth + cellWidth / 2;
                int y = i * cellHeight + cellHeight / 2 + textHeight;
                
                gui.addGraphicalElement(new Rectangle(
                    x, 
                    y, 
                    cellColor, 
                    cellColor, 
                    cellWidth - 1, 
                    cellHeight - 1
                ));
            }
        }
        
        // Display statistics at the top
        String stats = String.format(
            "Generation: %d | Satisfaction: %.1f%% | Threshold K=%d | Colors: %d", 
            generation, 
            grid.getSatisfactionRate(), 
            grid.getThreshold(), 
            grid.getNumColors()
        );
        
        gui.addGraphicalElement(new Text(
            windowWidth / 2, 
            15, 
            Color.BLACK, 
            stats
        ));
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SchellingGrid 
{
    private Cell[][] grid;
    private int width;
    private int height;
    private int threshold; // K value
    private int numColors;
    private double vacantRate;
    private Random random;
    
    // Constructor: initializes the grid with parameters
    public SchellingGrid(int width, int height, int numColors, int threshold, double vacantRate) 
    {
        this.width = width;
        this.height = height;
        this.numColors = numColors;
        this.threshold = threshold;
        this.vacantRate = vacantRate;
        this.random = new Random();
        this.grid = new Cell[height][width];
        initializeGrid();
    }
    
    // ============================================
    // STEP 1: INITIALIZE THE GRID
    // ============================================
    // Randomly distributes families and vacant homes
    private void initializeGrid() 
    {
        for (int i = 0; i < height; i++) 
        {
            for (int j = 0; j < width; j++) 
            {
                if (random.nextDouble() < vacantRate) 
                {
                    grid[i][j] = new Cell(0); // Vacant
                } 
                else 
                {
                    int color = random.nextInt(numColors) + 1; // Colors: 1, 2, ..., numColors
                    grid[i][j] = new Cell(color);
                }
            }
        }
    }
    
    // ============================================
    // STEP 2: COUNT DIFFERENT NEIGHBORS
    // ============================================
    // Counts how many neighbors have a different color
    // Uses circular grid
    private int countDifferentNeighbors(int row, int col) 
    {
        Cell currentCell = grid[row][col];
        if (currentCell.isVacant()) 
        {
            return 0;
        }
        
        int currentColor = currentCell.getColor();
        int differentCount = 0;
        
        // Check all 8 neighbors
        for (int dr = -1; dr <= 1; dr++) 
        {
            for (int dc = -1; dc <= 1; dc++) 
            {
                if (dr == 0 && dc == 0) continue; // Skip the cell itself
                
                // Circular grid: wrap around edges
                int newRow = (row + dr + height) % height;
                int newCol = (col + dc + width) % width;
                
                Cell neighbor = grid[newRow][newCol];
                
                // Count if neighbor is occupied and has different color
                if (neighbor.isOccupied() && neighbor.getColor() != currentColor) 
                {
                    differentCount++;
                }
            }
        }
        
        return differentCount;
    }
    
    // ============================================
    // STEP 3: COLLECT ALL VACANT HOMES
    // ============================================
    // Returns a list of all vacant positions
    // Uses Java ArrayList collection
    private List<Position> getVacantHomes() 
    {
        List<Position> vacantHomes = new ArrayList<>();
        
        for (int i = 0; i < height; i++) 
        {
            for (int j = 0; j < width; j++) 
            {
                if (grid[i][j].isVacant()) 
                {
                    vacantHomes.add(new Position(i, j));
                }
            }
        }
        
        return vacantHomes;
    }
    
    // ============================================
    // STEP 4: FIND UNHAPPY FAMILIES
    // ============================================
    // Identifies families with more than K different neighbors
    private List<Position> getUnhappyFamilies() 
    {
        List<Position> unhappyFamilies = new ArrayList<>();
        
        for (int i = 0; i < height; i++) 
        {
            for (int j = 0; j < width; j++) 
            {
                if (grid[i][j].isOccupied()) 
                {
                    int differentNeighbors = countDifferentNeighbors(i, j);
                    if (differentNeighbors > threshold) 
                    {
                        unhappyFamilies.add(new Position(i, j));
                    }
                }
            }
        }

        return unhappyFamilies;
    }
    
    // ============================================
    // STEP 5: SIMULATE ONE GENERATION
    // ============================================
    // Main simulation step: moves unhappy families to vacant homes
    public void simulateStep() 
    {
        List<Position> vacantHomes = getVacantHomes();
        List<Position> unhappyFamilies = getUnhappyFamilies();
        
        // Track which vacant homes have been used this step
        List<Boolean> vacantUsed = new ArrayList<>();
        for (int i = 0; i < vacantHomes.size(); i++) 
        {
            // all the vacant homes have not been used yet
            vacantUsed.add(false);
        }
        
        // Move each unhappy family to a vacant home
        for (Position familyPos : unhappyFamilies) 
        {
            // Find an available vacant home (to check if it's still available)
            List<Integer> availableIndices = new ArrayList<>();
            for (int i = 0; i < vacantHomes.size(); i++) 
            {
                if (!vacantUsed.get(i)) 
                {
                    availableIndices.add(i);
                }
            }
            
            if (!availableIndices.isEmpty()) 
            {
                // Choose a random available vacant home
                int randomIndex = availableIndices.get(random.nextInt(availableIndices.size()));
                Position newHome = vacantHomes.get(randomIndex);
                
                // Get family color
                int familyColor = grid[familyPos.getRow()][familyPos.getCol()].getColor();
                
                // Move family to new home
                grid[newHome.getRow()][newHome.getCol()].setColor(familyColor);
                
                // Old home becomes vacant
                grid[familyPos.getRow()][familyPos.getCol()].setColor(0);
                
                // Mark this vacant home as used
                vacantUsed.set(randomIndex, true);
                
                // Add old home to vacant list for potential next moves
                vacantHomes.add(familyPos);
                vacantUsed.add(false);
            }
        }
    }
    
    // ============================================
    // STEP 6: CALCULATE STATISTICS
    // ============================================
    // Returns percentage of satisfied families
    public double getSatisfactionRate() 
    {
        int totalFamilies = 0;
        int happyFamilies = 0;
        
        for (int i = 0; i < height; i++) 
        {
            for (int j = 0; j < width; j++) 
            {
                if (grid[i][j].isOccupied())
                {
                    totalFamilies++;
                    if (countDifferentNeighbors(i, j) <= threshold) 
                    {
                        happyFamilies++;
                    }
                }
            }
        }
        
        return totalFamilies > 0 ? (happyFamilies * 100.0 / totalFamilies) : 0.0;
    }
    
    // ============================================
    // STEP 7: GETTER METHODS FOR VISUALIZATION
    // ============================================
    public int getWidth() 
    {
        return width;
    }
    
    public int getHeight()
    {
        return height;
    }
    
    public Cell getCell(int row, int col) 
    {
        return grid[row][col];
    }
    
    public int getThreshold() 
    {
        return threshold;
    }

    public int getNumColors() 
    {
    return this.numColors;
    }
    
}
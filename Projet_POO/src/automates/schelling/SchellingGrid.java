package automates.schelling;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class SchellingGrid {
    private SchellingCell[][] cells;
    private final int height;
    private final int width;
    private final int numColors;
    private final int threshold;
    private final Random random;
    
    public SchellingGrid(int width, int height, int numColors, int threshold, double vacantRate) {
        this.width = width;
        this.height = height;
        this.numColors = numColors;
        this.threshold = threshold;
        this.random = new Random();
        this.cells = new SchellingCell[height][width];

        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (random.nextDouble() < vacantRate) {
                    cells[r][c] = new SchellingCell(0); 
                } else {
                    int color = 1 + random.nextInt(numColors);
                    cells[r][c] = new SchellingCell(color);
                }
            }
        }
    }
    
    public SchellingCell getCell(int row, int col) {
        return cells[row][col];
    }
    
    public int getHeight() {
        return height;
    }
    
    public int getWidth() {
        return width;
    }
    
    public int getThreshold() {
        return threshold;
    }
    
    public int getNumColors() {
        return numColors;
    }

    private int countDifferentNeighbors(int row, int col) {
        int myColor = cells[row][col].getColor();
        if (myColor == 0) return 0; 
        
        int differentCount = 0;
        
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                
                int nr = (row + dr + height) % height;
                int nc = (col + dc + width) % width;
                
                int neighborColor = cells[nr][nc].getColor();
                if (neighborColor != 0 && neighborColor != myColor) {
                    differentCount++;
                }
            }
        }
        
        return differentCount;
    }
    
    private List<int[]> getVacantPositions() {
        List<int[]> vacants = new ArrayList<>();
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (cells[r][c].isVacant()) {
                    vacants.add(new int[]{r, c});
                }
            }
        }
        return vacants;
    }
    
    public void simulateStep() {
        List<int[]> vacants = getVacantPositions();
        if (vacants.isEmpty()) return;
        
        List<int[]> toMove = new ArrayList<>();
   
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (!cells[r][c].isVacant()) {
                    if (countDifferentNeighbors(r, c) > threshold) {
                        toMove.add(new int[]{r, c});
                    }
                }
            }
        }
        
        for (int[] pos : toMove) {
            if (vacants.isEmpty()) break;
            
            int r = pos[0];
            int c = pos[1];
            int color = cells[r][c].getColor();
        
            int vacantIndex = random.nextInt(vacants.size());
            int[] vacant = vacants.get(vacantIndex);
            
            cells[vacant[0]][vacant[1]].setColor(color);
            cells[r][c].setColor(0);

            vacants.remove(vacantIndex);
            vacants.add(new int[]{r, c});
        }
    }

    public double getSatisfactionRate() {
        int total = 0;
        int satisfied = 0;
        
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (!cells[r][c].isVacant()) {
                    total++;
                    if (countDifferentNeighbors(r, c) <= threshold) {
                        satisfied++;
                    }
                }
            }
        }
        
        return total == 0 ? 1.0 : (double) satisfied / total;
    }
}
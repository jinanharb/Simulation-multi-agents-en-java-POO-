package automates.schelling;

import automates.Automate;
import java.awt.Color;


public class SchellingAutomateAdapteur implements Automate {
    private final SchellingGrid grid;
    private final int[][] initialColors;
    private final Color[] palette;
    
    public SchellingAutomateAdapteur(int width, int height, int numColors, 
                                      int threshold, double vacantRate) {
        this.grid = new SchellingGrid(width, height, numColors, threshold, vacantRate);
        this.initialColors = new int[height][width];
        
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                initialColors[r][c] = grid.getCell(r, c).getColor();
            }
        }
        
        this.palette = buildPalette(numColors);
    }
    
    private Color[] buildPalette(int numColors) 
    {
        Color[] base = new Color[] {
            Color.WHITE,  
            Color.RED,     
            Color.BLUE,    
            Color.GREEN,   
            Color.ORANGE,  
            Color.MAGENTA  
        };
        
        Color[] p = new Color[Math.max(numColors + 1, base.length)];
        p[0] = base[0];
        for (int i = 1; i < p.length; i++) {
            p[i] = base[i % base.length];
        }
        return p;
    }
    
    @Override
    public void evolve() {
        grid.simulateStep();
    }
    
    @Override
    public void genSuiv() {
        grid.simulateStep();
    }
    
    @Override
    public void restart() {
        for (int r = 0; r < getLign(); r++) {
            for (int c = 0; c < getCol(); c++) {
                grid.getCell(r, c).setColor(initialColors[r][c]);
            }
        }
    }
    
    @Override
    public int getEtat(int l, int c) {
        return grid.getCell(l, c).getColor();
    }
    
    @Override
    public int getLign() {
        return grid.getHeight();
    }
    
    @Override
    public int getCol() {
        return grid.getWidth();
    }
    
    @Override
    public Color getColor(int etat) {
        if (etat < 0) return Color.BLACK;
        if (etat >= palette.length) etat = etat % palette.length;
        return palette[etat];
    }
    
    public double getSatisfactionRate() 
    {
        return grid.getSatisfactionRate();
    }
    
    public int getThreshold() {
        return grid.getThreshold();
    }
    
    public int getNumColors() {
        return grid.getNumColors();
    }
}

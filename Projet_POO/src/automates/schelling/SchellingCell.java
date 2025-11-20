package automates.schelling;

import automates.Automate;

public class SchellingCell {
    private int color;  
    
    public SchellingCell(int color) {
        this.color = color;
    }
    
    public int getColor() {
        return color;
    }
    
    public void setColor(int color) {
        this.color = color;
    }
    
    public boolean isVacant() {
        return color == 0;
    }
}
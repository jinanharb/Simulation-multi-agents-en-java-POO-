public class Cell 
{
    private int color; // 0 = vacant, 1+ = family colors
    
    public Cell(int color) 
    {
        this.color = color;
    }
    
    public int getColor() 
    {
        return color;
    }
    
    public void setColor(int color) 
    {
        this.color = color;
    }
    
    public boolean isVacant() 
    {
        return color == 0;
    }
    
    public boolean isOccupied() 
    {
        return color != 0;
    }
}

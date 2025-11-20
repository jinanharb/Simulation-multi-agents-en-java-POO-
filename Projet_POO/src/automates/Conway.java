package automates;
import java.awt.Color;
import java.util.Random;

public class Conway extends AutomateAbstrait{
    public Conway(int n, int m){
        super(randomInit(n,m));
    }
    private static int[][] randomInit (int n, int m){
        int[][] grid = new int[n][m];
        Random rand = new Random();
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                grid[i][j]=rand.nextInt(2); //0 pour mort, 1 pour vivant
            }
        }
        return grid;
    }

    @Override
    protected int etatSuiv(int l, int c){
        int voisins=cptvoisins(grid,l,c);
        if (grid[l][c] == 1) {
            // cellule vivante : reste vivante si 2 ou 3 voisins
            if (voisins == 2 || voisins == 3) {
                return 1;
            } else {
                return 0;
            }
        } else {
            // cellule morte : devient vivante si exactement 3 voisins
            if (voisins == 3) {
                return 1;
            } else {
                return 0;
            }
        }
    }  
    //Compter le nombre de voisins vivants
    private int cptvoisins(int[][] grid, int l, int c) {
        int count = 0;
        for (int i = l - 1; i <= l + 1; i++) {
            for (int j = c - 1; j <= c + 1; j++) {
                if (i == l && j == c) continue; // ne compte pas soi-même
                if (i >= 0 && i < n && j >= 0 && j < m) {
                    count += grid[i][j];
                }
            }
        }
        return count;
    }

    @Override
    public Color getColor (int etat){
        if (etat==1){
            return Color.WHITE;
        } else{
            return Color.BLACK;
        }
    }
    @Override
    public String toString(){
        String ch="";
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                ch += grid [i][j] + " ";
            }
            ch += "\n"; 
        }
        return ch;
    }

}
import java.util.Random;
class Conway{
    private int[][] conway;
    private int n; //nb lignes
    private int m; //nb colonnes
    public Conway(int n, int m){
        this.n=n;
        this.m=m;
        this.conway= new int[n][m];

        Random rand = new Random();
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                conway[i][j]=rand.nextInt(2); //0 pour mort, 1 pour vivant
            }
        }
    }
    @Override
    public String toString(){
        String ch="";
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                ch += conway [i][j] + " ";
            }
            ch += "\n"; 
        }
        return ch;
    }
    public int[][] getConway() {
        return conway;
    }

    public void evoluer() {
        // Créer une copie de la grille actuelle (état précédent)
        int[][] prev = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                prev[i][j] = conway[i][j];
            }
        }
        // Créer une nouvelle grille vide pour stocker la nouvelle génération
        int[][] newGrid = new int[n][m];

        // Calculer la nouvelle génération à partir de l'état précédent
        for (int l = 0; l < n; l++) {
            for (int c = 0; c < m; c++) {
                int voisins = cptvoisins(prev, l, c); //fct cptvoisins écrite après

                if (prev[l][c] == 1) {
                    // cellule vivante : reste vivante si 2 ou 3 voisins
                    if (voisins == 2 || voisins == 3) {
                        newGrid[l][c] = 1;
                    } else {
                        newGrid[l][c] = 0;
                    }
                } else {
                    // cellule morte : devient vivante si exactement 3 voisins
                    if (voisins == 3) {
                        newGrid[l][c] = 1;
                    } else {
                        newGrid[l][c] = 0;
                    }
                }
            }
        }
        conway = newGrid;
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
}
package automates;

public abstract class AutomateAbstrait implements Automate{
    protected int[][] grid;
    protected int[][] initGrid;
    protected final int n;
    protected final int m;

    protected AutomateAbstrait (int[][] initGrid){
        if (initGrid == null || initGrid.length == 0 || initGrid[0].length == 0) {
            throw new IllegalArgumentException("La grille initiale doit être non vide");
        }
        this.n = initGrid.length;
        this.m = initGrid[0].length;
        this.initGrid = copy(initGrid);
        this.grid = copy(initGrid);
    }

    protected static int[][] copy(int[][] src){
        int[][] prev = new int[src.length][src[0].length];
        for (int i = 0; i < src.length; i++) {
            for (int j=0 ; j < src[i].length; j++){
                prev[i][j] = src[i][j];
            }
        }
        return prev;
    }

    @Override
    public void restart(){
        grid = copy(initGrid);
    }

    @Override
    public int getEtat(int n, int m){
        return grid[n][m];
    }

    @Override
    public int getLign(){
        return n;
    }

    @Override
    public int getCol(){
        return m;
    }

    protected abstract int etatSuiv(int l, int c);

    public void genSuiv(){ //la génération suivante
        int[][] newGrid = new int[n][m];
        for (int l=0 ; l<n ; l++){
            for (int c=0 ; c<m ; c++){
                newGrid[l][c]=etatSuiv(l,c);
            }
        }
        this.grid = newGrid;
    }
    @Override
    public void evolve() {
        genSuiv();
    }

}

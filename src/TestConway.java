class TestConway{
    public static void main (String[] args){
        Conway jeu = new Conway(5, 8);
        System.out.println("_______ La grille initiale est : _______");
        System.out.println(jeu); 
        jeu.evoluer();
        System.out.println("_______ Génération 1 _______");
        System.out.println(jeu);
    }
}
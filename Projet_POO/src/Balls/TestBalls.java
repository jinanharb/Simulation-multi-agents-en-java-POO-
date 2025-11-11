public class TestBalls 
{
    public static void main(String[] args) 
    {
        // Création d'une instance de Balls
        Balls balls = new Balls();
        
        // Affichage des positions initiales
        System.out.println("Positions initiales :");
        System.out.println(balls);
        
        // Translation de (10, 20)
        balls.translate(10, 20);
        System.out.println("\nAprès translate(10, 20) :");
        System.out.println(balls);
        
        // Nouvelle translation de (-5, 15)
        balls.translate(-5, 15);
        System.out.println("\nAprès translate(-5, 15) :");
        System.out.println(balls);
        
        // Retour à la position initiale
        balls.reInit();
        System.out.println("\nAprès reInit() :");
        System.out.println(balls);
    }
}
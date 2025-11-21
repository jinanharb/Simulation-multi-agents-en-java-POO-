public class TestBalls 
{
    public static void main(String[] args) 
    {
        Balls balls = new Balls();
        
        System.out.println("Positions initiales :");
        System.out.println(balls);
    
        balls.translate(10, 20);
        System.out.println("\nAprès translate(10, 20) :");
        System.out.println(balls);
        
        balls.translate(-5, 15);
        System.out.println("\nAprès translate(-5, 15) :");
        System.out.println(balls);
        
        balls.reInit();
        System.out.println("\nAprès reInit() :");
        System.out.println(balls);
    }
}
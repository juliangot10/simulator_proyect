import java.util.Scanner;
/**
 * Write a description of class main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        System.out.println("Altura de la torre:");
        int maxHeight= sc.nextInt();
        
        System.out.println("Ancho de la torre:");
        int width=sc.nextInt();
        
        Tower t= new Tower(maxHeight,width);
        t.makeVisible();
    }
}

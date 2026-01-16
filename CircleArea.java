import java.util.Scanner;

public class CircleArea {
        
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double PI = 3.1416;
        double radius, area;

        System.out.println("Type the radius of the Circle from whic h you wish to know the Area");
        radius = scanner.nextDouble();

        area = PI * (radius * radius);

        System.out.println("The area of the Circle is: " + area);
        
    }  
        
}
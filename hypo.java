import java.util.Scanner;

public class hypo {

	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
        System.out.println("enter your first side");
        int a=scanner.nextInt();
        System.out.println("enter your second side");
        int c=scanner.nextInt();
        int z=(int) Math.sqrt((a*a)+(c*c));
        System.out.println("value of hypotenious side is "+ z);

 
	}

}

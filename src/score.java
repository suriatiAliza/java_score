import java.util.Scanner;

public class score {
    public static void main (){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String Name = sc.nextLine();
        System.out.print("Enter Score ( 0-100): ");
        int score = sc.nextInt();


        if (score >= 80 && score <= 100) {
            System.out.println("A");
        } else if (score >= 60 && score < 80 ) {
            System.out.println("B");
        } else if (score >= 40 && score < 60) {
            System.out.println("C");
        }
        else if (score >= 0 && score < 40){
            System.out.println("FAIL");
        }
        else {
            //System.out.println("Invalid score");
        }

    }
}
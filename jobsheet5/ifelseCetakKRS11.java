import java.util.Scanner;

public class ifelseCetakKRS11 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("---Print KRS Siakad---");
            System.out.println("Enter current semester = ");
            int semester = sc.nextInt();

            switch (semester) {
            case 1:
                System.out.println("KRS Semester 1 Is Displayed");
                break;
            case 2:
                System.out.println("KRS Semester 2 Is Displayed");
                break;
            case 3:
                System.out.println("KRS Semester 3 Is Displayed");
                break;
            case 4:
                System.out.println("KRS Semester 4 Is Displayed");
                break;
            case 5:
                System.out.println("KRS Semester 5 Is Displayed");
                break;
            case 6:
                System.out.println("KRS Semester 6 Is Displayed");
                break;
            case 7:
                System.out.println("KRS Semester 7 Is Displayed");
                break;
            default:
            System.out.println("Invalid Semester");

            }
        }

    }
    
}
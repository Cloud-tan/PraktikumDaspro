import java.util.Scanner;

public class nestedUjianSkripsi11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String message ="";

        System.out.println("Has the student been cleared of compesation? (T/F or YES/NO)");
        String compesationStatus = sc.nextLine().trim();
        boolean free = compesationStatus.equalsIgnoreCase("Y") || compesationStatus.equalsIgnoreCase("YES");

        System.out.println("Enter the number of guidance logs with supervisor1 = ");
        int supervisor1 = sc.nextInt();
                System.out.println("Enter the number of guidance logs with supervisor2 = ");
        int supervisor2 = sc.nextInt();

        if (free) {
            
        }
            if (supervisor1 >= 8 && supervisor2 >= 4 ) {
                message = "All the requirements are met. The student may register for the thesis exam";
            } else if (supervisor1 < 8 && supervisor2 < 4) {
                message = "Failed: Guidance logs with supervisor 1 are fewer than 8 AND supervisor 2 fewer than 4";
            } else if (supervisor1 < 8 && supervisor2 >= 4) {
                message = "Failed: Guidance logs with Supervisor 1 are fewer than 8";
            } else if (supervisor1 >= 8 && supervisor2 < 4) {
                message = "Failed: Guidance logs with Supervisor 2 are fewerr than 4";
            } else {
                message = "Failed: The student has not been cleared of compwnsation";
            }
            System.out.println(message);
        }
    }

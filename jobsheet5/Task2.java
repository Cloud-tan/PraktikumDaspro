import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int angka;
        System.out.println("Input Angka = ");
        angka = sc.nextInt();

        if (angka % 2 == 0) {
            System.out.println("Even (Genap)");
        } else {
            System.out.println("Odd (ganjil)");
        }
    }
}

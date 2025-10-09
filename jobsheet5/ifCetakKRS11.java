import java.util.Scanner;

public class ifCetakKRS11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("-----Print KRS Siakad-----");
        System.out.println("Have  the tution fees been pay in full? (True/False) =");
        boolean uktlunas = input.nextBoolean();

        if (uktlunas) {
            System.out.println("-----------UKT payment has been verified----------");
            System.out.println("KRS now can be printed and you can ask the academic advisor to sign it");
        } else {
            System.out.println("Registration rejected. Please pay UKT first");
        }
        
        
        //Ternary Operator Form
        String message = uktlunas
            ? "UKT Payment has been verifed\n KRS now can be printed and you can ask the academic advisor to sign it"
            : "Registration rejected. Please pay UKT first.";
        System.out.println(message);
        
        input.close();
    }
}
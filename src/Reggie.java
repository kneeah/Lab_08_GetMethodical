
import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String ssnPattern = "^\\d{3}-\\d{2}-\\d{4}$";
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####)", ssnPattern);
        System.out.println("Your SSN is: " + ssn);

        String mNumberPattern = "^(M|m)\\d{5}$";
        String mNumber = SafeInput.getRegExString(in, "Enter your UC Student M number (M#####)", mNumberPattern);
        System.out.println("Your M number is: " + mNumber);

        String menuPattern = "^[OoSsVvQq]$";
        String menuChoice = SafeInput.getRegExString(in, "Enter menu choice (O=Open, S=Save, V=View, Q=Quit)", menuPattern);
        System.out.println("Your menu choice is: " + menuChoice.toUpperCase());

        switch(menuChoice.toUpperCase()) {
            case "O":
                System.out.println("You selected: Open");
                break;
            case "S":
                System.out.println("You selected: Save");
                break;
            case "V":
                System.out.println("You selected: View");
                break;
            case "Q":
                System.out.println("You selected: Quit");
                break;
        }
    }
}
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number: ");
        double fnum = input.nextDouble();

        System.out.println("Enter Second number: ");
        double snum = input.nextDouble();

        System.out.println("Enter third number: ");
        double thnum = input.nextDouble();

        System.out.println("The smallest value is " + smallest(fnum, snum, thnum));

        System.out.println("Enter number: ");
        int number2 = input.nextInt();

        System.out.println("The number " + number2 + check(number2));

        input.nextLine();


        System.out.print("1- A password must have at least eight characters.\n" +
                         "2- A password consists of only letters and digits.\n"+
                         "3- A password must contain at least two digits.\n");

        System.out.println("You are agreeing to the above Terms and Conditions.");

        System.out.println("Enter Password: ");
        String password = input.nextLine();

        System.out.println(check2(password));


    }
/*
1 - Write a Java method to find the smallest number among three
numbers.

Test Data:

Input the first number: 25

Input the Second number: 37

Input the third number: 29

Expected Output:

The smallest value is 25.0
 */

    public static double smallest(double fnum, double snum, double thnum) {
        if (fnum <= snum && fnum <= thnum) {
            return fnum;
        } else if (snum <= fnum && snum <= thnum) {
            return snum;
        } else {
            return thnum;
        }
    }

/*
2 - Write a Java method that check if the entered number is negative or positive or zero.
 */

    public static String check(int number2) {
        if (number2 > 0) {
            return " positive";
        } else if (number2 < 0) {
            return " negative";
        } else {
            return " zero";
        }
    }

    /*
    3 - Write a Java method to check whether a string is a valid password.
        Password rules:
        A password must have at least ten characters.
        A password consists of only letters and digits.
        A password must contain at least two digits.

        Expected Output:

        1. A password must have at least eight characters.
        2. A password consists of only letters and digits.
        3. A password must contain at least two digits.

        Input a password (You are agreeing to the above Terms and Conditions.):
        abcd 1234 Password is valid: abcd1234
         */
    public static String check2(String password) {
        if (password.length() < 8) {
            return password + " A password must have at least eight characters.";
        }

        int digits = 0;
        int letters = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isLetter(ch)) {
                letters++;
            } else {
                return password + " A password consists of only letters and digits.";
            }
        }

        if (letters >= 1 && digits >= 2) {
            return "Password is valid: " + password;
        } else {
            return password + " A password must contain letters and at least two digits.";
        }
    }
}







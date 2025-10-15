import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Scanner
        Scanner in = new Scanner(System.in);
        //menu
        while(true) {
            System.out.print(
                    "1- 100 numbers (fizzbuzz)\n" +
                    "2- String reverser\n" +
                    "3- Factorial calculator\n" +
                    "4- Power calculator\n" +
                    "5- Sum of even and Sum of odd\n" +
                    "6- prime number indicator\n" +
                    "7- 4 weeks printer\n" +
                    "8- Palindrome word checker\n" +
                    "any other to exit\n\n" +
                    "Choose from the above menu: ");
            switch (in.nextInt()) {
                case 1 -> {
                    //-------------------------------------------------------Question 1---------------------------------------------------------
                /* 1-Write a program that prints the numbers from 1 to 100
                if number is multiple of 3 prints Fizz
                if number is multiple of 5 prints buzz
                if both prints FizzBuzz
                else print the number
                 */
                    System.out.println("This is 100 numbers Question.");


                    //Loop from 1 to 100
                    for (int i = 1; i <= 100; i++) {

                        String s;
                        if (i % 3 == 0 && i % 5 == 0)
                            s = "FizzBuzz";
                        else if (i % 3 == 0)
                            s = "Fizz";
                        else if (i % 5 == 0)
                            s = "Buzz";
                        else
                            s = "" + i; //concatenation with string is a way to cast to string, You can also use **String.valueOf(i);**

                        //Some format:
                        System.out.printf("%-10s", s);
                        if (i % 10 == 0)
                            System.out.println();
                    }//End For Loop

                    System.out.println("--------------------------------------------------------------------------------------------------------\n");
                    //-----------------------------------------------------Question 1 end-------------------------------------------------------
                }
                case 2 -> {
                    //-------------------------------------------------------Question 2---------------------------------------------------------
                    /* 2-Write a program that reverse a String */
                    System.out.println("This is the string reverser.");

                    //Ask user to enter a String
                    System.out.print("Please enter a string to reverse it for you: ");
                    in.nextLine();
                    String originalString = in.nextLine();

                    //main logic
                    String reversedString = "";
                    for (int i = originalString.length() - 1; i >= 0; i--) { //loops that starts from the end of the string to its start.
                        reversedString += originalString.charAt(i);
                    }

                    //result print
                    System.out.println("The reversed String is: " + reversedString);

                    System.out.println("--------------------------------------------------------------------------------------------------------\n");
                    //-----------------------------------------------------Question 2 end-------------------------------------------------------
                }
                case 3 -> {
                    //-------------------------------------------------------Question 3---------------------------------------------------------
                    /* 3-Write a program that finds factorial value of any number entered */
                    System.out.println("This is the factorial calculator.");

                    //Ask user to enter a number
                    System.out.print("Please enter a number to calculate its factorial (x!): ");
                    int inputNumber = in.nextInt();
                    //in case if user enter a negative input which is invalid for factorial
                    while (inputNumber < 0) {
                        System.out.print("you enter an invalid number, Please enter a number greater than or equal 0: ");
                        inputNumber = in.nextInt();
                    }

                    //main logic
                    int factorialValue = 1; //choose this line to be out of for loop to cover case of 0! which equals 1
                    for (int i = 2; i <= inputNumber; i++) {
                        factorialValue *= i;
                    }
                    System.out.println("The " + inputNumber + "! = " + factorialValue);

                    System.out.println("--------------------------------------------------------------------------------------------------------\n");
                    //-----------------------------------------------------Question 3 end-------------------------------------------------------
                }
                case 4 -> {
                    //-------------------------------------------------------Question 4---------------------------------------------------------
        /* Write a program that takes to numbers from user
         and find the result of one number powered to another
         */
                    System.out.println("This is the power calculator.");

                    //Ask user to input base and exponent
                    System.out.print("Please enter the base: ");
                    int base = in.nextInt();
                    System.out.print("please enter the exponent: ");
                    int exponent = in.nextInt();

                    //main logic
                    //prepare to cover negative exponent case for example ( base^-exponent = 1/base^exponent )
                    boolean isNegativeExponent = exponent < 0;
                    if (isNegativeExponent)
                        exponent = -exponent; // flip the sign of exponent to calculate divisor of (1/3^2)

                    //multiply the base to itself exponent times
                    double result = 1;
                    for (int i = 0; i < exponent; i++) {
                        result *= base;
                    }
                    if (isNegativeExponent)
                        result = 1 / result; //find the result of 1/base^exponent

                    //print the result
                    System.out.println("The result is: " + result);

                    System.out.println("--------------------------------------------------------------------------------------------------------\n");
                    //-----------------------------------------------------Question 4 end-------------------------------------------------------
                }
                case 5 -> {
                    //-------------------------------------------------------Question 5---------------------------------------------------------
        /* write a program that takes a set of integers
        then display the sum of even numbers
        and the sum of odd numbers
         */
                    System.out.println("This is the sum of even and odd calculator");

                    //Ask user about the number of the numbers he wants to enter
                    System.out.print("How many numbers you want to add: ");
                    int noInputNumbers = in.nextInt();

                    //main logic
                    int oddSum = 0;
                    int evenSum = 0;
                    for (int i = 0; i < noInputNumbers; i++) {
                        System.out.printf("Enter number%d: ", i+1);
                        int inputNum = in.nextInt();
                        if (inputNum % 2 == 0)
                            evenSum += inputNum;
                        else
                            oddSum += inputNum;
                    }
                    System.out.println("Sum of even numbers is: " + evenSum + "\nSum of odd numbers is: " + oddSum);

                    System.out.println("--------------------------------------------------------------------------------------------------------\n");
                    //-----------------------------------------------------Question 5 end-------------------------------------------------------
                }
                case 6 -> {
                    //-------------------------------------------------------Question 6---------------------------------------------------------
        /* Write a program that prompts the user to input a positive integer
        then indicate if it's a prime number or not.
         */
                    System.out.println("This is prime number indicator.");

                    //Ask user to enter a positive number
                    System.out.print("Enter a positive number to check if it's a prime: ");
                    int number = in.nextInt();
                    while (number < 1) { // to handle not positive enter case
                        System.out.print("invalid input. try again, enter a positive number (greater than or equal 1): ");
                        number = in.nextInt();
                    }

                    //main logic
                    /*

                     */
                    int lowestDevisor = number;
                    boolean isPrime = true;
                    if (number != 2 && number % 2 == 0) { //any even number other than 2 isn't a prime
                        isPrime = false;
                    } else {
                        //since the number is not even so I can skip trying to divide on any even number (i+=2).
            /*I do a search from a while before. I came to that
             if any number isn't a prime so it has at least one divisor that is less than the square root of this non-prime number,
             so I change the condition to '''i <= sqrt(number)''' instead of i<number for efficiency.
             */
                        for (int i = 3; i < Math.sqrt(number); i += 2) {
                            if (number % i == 0) {
                                isPrime = false;
                                lowestDevisor = i;
                                break;
                            }
                        }
                    }
                    System.out.println(isPrime ? "Yes, it's a prime number" : ("It's not a prime number and lowest divisor is:" + lowestDevisor));

                    System.out.println("\n------------------------------------------------------------------------------------------------------");
                    //-----------------------------------------------------Question 6 end-------------------------------------------------------
                }
                case 7 -> {
                    //-------------------------------------------------------Question 7---------------------------------------------------------
                    /* 7- print for weeks with 7 days */
                    System.out.println("This is 4 weeks printer");

                    for (int i = 1; i <= 4; i++) {
                        System.out.println("Week " + i);
                        for (int j = 1; j <= 7; j++) {
                            System.out.println("Day " + j);
                        }
                    }

                    System.out.println("\n------------------------------------------------------------------------------------------------------");
                    //-----------------------------------------------------Question 7 end-------------------------------------------------------
                }
                case 8 -> {
                    //-------------------------------------------------------Question 8---------------------------------------------------------
                    /* 8- Write a program that checks if a word is a palindrome */
                    System.out.println("This is the palindrome checker.");

                    //Ask user to enter a word to check it
                    System.out.print("Please enter a word to check if it's a palindrome word: ");
                    String word = in.next();

                    //main logic
                    boolean isPalindrome = true;
                    for (int i = 0; i < word.length() / 2; i++) {
                        if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
                            isPalindrome = false;
                            break;
                        }
                    }

                    //print
                    System.out.println(isPalindrome ? "Nice, it's a palindrome word" : "it's not a palindrome word");

                    System.out.println("\n------------------------------------------------------------------------------------------------------");
                    //-----------------------------------------------------Question 8 end-------------------------------------------------------
                }
                default -> {
                    System.out.println("Goodbye!");
                    System.exit(0);
                }
            }
        }
    }
}
/**
*****************************************************************************************************
* By writing your name in the space provided below, you are honouring the CIS academic honesty pledge 
* “I have neither given nor received unauthorized aid on this piece of work.”
* NAME: Hakan WU
*****************************************************************************************************
*/

public class Main {

    public static void main(String[] args) {
        // call each method and print the result
        int sumTwo = add(5, 7);
        System.out.println(sumTwo);

        int sumFour = add(5, 7, 6, 6);
        System.out.println(sumFour);

        String morningText = morningGreeting("Toby Fox");
        System.out.println(morningText);

        String afternoonText = afternoonGreeting("Mac Miller");
        System.out.println(afternoonText);

        String tripled = triple("oohbaby");
        System.out.println(tripled);

        double halfNumber = half(19);
        System.out.println(halfNumber);

        int roundedPositive = roundPositiveValueToNearestInteger(8.5);
        System.out.println(roundedPositive);

        int roundedNegative = roundNegativeValueToNearestInteger(-8.5);
        System.out.println(roundedNegative);
    }

    // 1. add
    public static int add(int firstNumber, int secondNumber) {
        // add the two numbers together
        return firstNumber + secondNumber;
    }

    // 2. add
    public static int add(int firstNumber, int secondNumber, int thirdNumber, int fourthNumber) {
        // call the 2-number add method three times
        return add(add(firstNumber, secondNumber), add(thirdNumber, fourthNumber));
    }

    // 3. morningGreeting
    public static String morningGreeting(String name) {
        // put the name in the greeting
        return "早上好, " + name + "!";
    }

    // 4. afternoonGreeting
    public static String afternoonGreeting(String name) {
        // same as morning but afternoon
        return "下午好, " + name + "!";
    }

    // 5. triple
    public static String triple(String text) {
        // repeat the text three times
        return text + text + text;
    }

    // 6. half
    public static double half(int number) {
        // divide by 2.0 so it keeps decimals
        return number / 2.0;
    }

    // 7. roundPositiveValueToNearestInteger
    public static int roundPositiveValueToNearestInteger(double value) {
        // add 0.5 then cast to int to round up
        return (int) (value + 0.5);
    }

    // 8. roundNegativeValueToNearestInteger
    public static int roundNegativeValueToNearestInteger(double value) {
        // subtract 0.5 then cast to int to round down
        return (int) (value - 0.5);
    }
}
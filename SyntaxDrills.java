public class SyntaxDrills {

    public static void main(String[] args) {

        // TASK 1.1 — Identifier Validation
        int validName = 10;
        int _count = 20;
        int $price = 30;

        // int 2number = 5;  // Illegal: an identifier cannot start with a digit.
        // int my-name = 5;  // Illegal: a hyphen is not allowed in an identifier.
        // int class = 5;    // Illegal: "class" is a reserved Java keyword.

        System.out.println("Legal identifiers: " + validName + ", " + _count + ", " + $price);

        // TASK 1.2 — Case Sensitivity
        int score = 10;
        int Score = 20;
        int SCORE = 30;

        System.out.println("score = " + score);
        System.out.println("Score = " + Score);
        System.out.println("SCORE = " + SCORE);

        // TASK 1.3 — The Constant
        final int MAX_SCORE = 100;
        // MAX_SCORE = 90; // Compiler error: a final variable cannot be reassigned.
        System.out.println("Constant MAX_SCORE = " + MAX_SCORE);

        // TASK 1.4 — Floating Point Suffixes
        // float wrongFloat = 10.5; // Compiler error: decimal literals are double by default.
        float correctFloat = 10.5f; // The f suffix makes the literal a float.
        System.out.println("Float value = " + correctFloat);

        // TASK 1.5 — String vs Char
        char c = 'A';
        String s = "A";

        // c = s; // Compiler error: a String cannot be assigned to a char.
        // s = c; // Compiler error: a char cannot be assigned directly to a String.
        System.out.println("char c = " + c + ", String s = " + s);

        // TASK 1.6 — Integer Truncation
        int a = 10;
        int b = 3;
        double division = a / b;
        System.out.println("10 / 3 stored in double = " + division);
        // The division is performed as integer division first, so the fractional part is discarded.
        // The result is 3, which is then converted to 3.0. Use (double) a / b to get decimals.

        // TASK 1.7 — Implicit Widening
        byte smallNumber = 25;
        long largeNumber = smallNumber;
        System.out.println("Widened byte to long = " + largeNumber);

        // TASK 1.8 — Explicit Narrowing
        double d = 9.99;
        int narrowedNumber = (int) d;
        System.out.println("9.99 cast to int = " + narrowedNumber);
        // Casting from double to int removes the fractional part; it does not round.

        // TASK 1.9 — The Modulus Logic
        int number = 157;
        int remainder = number % 2;
        System.out.println("157 % 2 = " + remainder);
        System.out.println(remainder == 0 ? "157 is even" : "157 is odd");

        // TASK 1.10 — Escape Formatting
        System.out.println("1\t2\t3\n4\t5\t6\n7\t8\t9");

        // TASK 1.11 — Array Bounds
        int[] numbers = new int[3];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        // numbers[3] = 40; // Runtime error: valid indexes are 0, 1, and 2.
        System.out.println("Array length = " + numbers.length);

        // TASK 1.12 — Array Shortcut
        int[] favoriteNumbers = {7, 12, 21, 42, 99};
        System.out.println("First favorite number = " + favoriteNumbers[0]);
        System.out.println("Last favorite number = " + favoriteNumbers[favoriteNumbers.length - 1]);
    }
}


// TASK 2 — GradeBook Logic Container
class GradeBook {

    String studentName;
    int assignmentScore;
    int examScore;
    double finalGrade;

    // Constructor: initializes the student's name and scores.
    GradeBook(String name, int aScore, int eScore) {
        studentName = name;
        assignmentScore = aScore;
        examScore = eScore;
    }

    void calculateResult() {
        // Explicit casting converts the integer scores to double before calculation.
        finalGrade = (double) assignmentScore * 0.40
                   + (double) examScore * 0.60;
    }

    void displaySummary() {
        System.out.println("Name: " + studentName
                + "\nRaw Scores: " + assignmentScore + " | " + examScore
                + "\nFinal Weighted Grade: " + finalGrade + "%");
    }

    public static void main(String[] args) {
        GradeBook student = new GradeBook("Alex", 85, 90);
        student.calculateResult();
        student.displaySummary();
    }
}


// TASK 3 — The Financial Calculator
/**
 * Calculates the future value of an investment with compound interest.
 *
 * Formula: Total = Principal * (1 + Rate)^Years.
 * The rate is expressed as a decimal (for example, 5% = 0.05).
 *
 * @author Danylenko
 */
class InvestmentTracker {

    double principal;
    double interestRate;
    int years;

    InvestmentTracker(double principal, double interestRate, int years) {
        this.principal = principal;
        this.interestRate = interestRate;
        this.years = years;
    }

    double calculateTotal() {
        return principal * Math.pow(1 + interestRate, years);
    }

    public static void main(String[] args) {
        InvestmentTracker investment = new InvestmentTracker(1000.0, 0.05, 10);
        System.out.printf("Total investment after %d years: $%.2f%n",
                investment.years, investment.calculateTotal());
    }
}

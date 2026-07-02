import java.util.Scanner; // Import the Scanner class to read user input

public class Main {
    public static void main(String[] args) {
        // Create a Scanner object for terminal input
        Scanner scanner = new Scanner(System.in);
        
        // 1. Basic Output and Variable Declaration
        System.out.println("--- Welcome to Java ---");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); 
        
        System.out.print("Enter your birth year: ");
        int birthYear = scanner.nextInt();
        
        // 2. Simple Arithmetic Calculation
        int currentYear = 2026;
        int age = currentYear - birthYear;
        System.out.println("Hello, " + name + "! You are approximately " + age + " years old.");
        
        // 3. Conditional Statement (If-Else)
        if (age >= 18) {
            System.out.println("Status: You are an adult.");
        } else {
            System.out.println("Status: You are a minor.");
        }
        
        // 4. Loop Structure (For Loop)
        System.out.println("\nCounting down to your next adventure:");
        for (int i = 3; i > 0; i--) {
            System.out.println(i + "...");
        }
        System.out.println("Blast off! 🚀");
        
        // Always close the scanner object to prevent memory leaks
        scanner.close();
    }
}

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Total months to goal (recommended 12): ");
        int totalMonths = scanner.nextInt();
        if (totalMonths < 1 || totalMonths > 24) {
            System.out.println("❌ Error: Total months must be between 1 and 24");
            System.exit(1);
        }
            System.out.print("Current month (1 to " + totalMonths + "): ");
            int currentMonth = scanner.nextInt();
            if (currentMonth > totalMonths || currentMonth <1){
                System.out.println("❌ Error: Total months must be between 1 and " +totalMonths);
                System.exit(1);
            }
            System.out.println("\n=== LEARNING PLAN ===");
            for (int month = 1; month <= totalMonths; month++) {
                if (month < currentMonth) {
                    System.out.println("Month " + month + ": ✅ Done");
                } else if (month == currentMonth) {
                    System.out.println("Month " + month + ": 🔥 Now");
                } else {
                    System.out.println("Month " + month + ": ⏳ Later");
                }
            }
        int completed = currentMonth - 1;
        double progress = (completed * 100.0) / totalMonths;
        int remaining = totalMonths - completed;

        System.out.println("\n=== SUMMARY ===");
        System.out.println("Completed: " + completed + " of " + totalMonths + " months (" + String.format("%.0f", progress) + "%)");
        System.out.println("Remaining: " + remaining + " months");
        System.out.println("Goal: Java Developer");
        System.out.println("\nKeep going! 💪");
    }
}
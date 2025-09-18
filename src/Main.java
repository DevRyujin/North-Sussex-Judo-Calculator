import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner register = new Scanner(System.in);

        // ======================================================
        // Welcome Message, Training Plan prices and Weight Category
        // ======================================================
        System.out.println("             ----------------------------------------");
        System.out.println("            |      Welcome to North Sussex Judo      |");
        System.out.println("             ----------------------------------------");

        System.out.println();
        System.out.println(" ---------------------------------------------------------------");
        System.out.println("|                   Training Plan - Prices ($USD)               |");
        System.out.println(" ---------------------------------------------------------------");
        System.out.println("| Beginner (2 sessions per week) - weekly fee       |   $25.00  |");
        System.out.println("| Intermediate (2 sessions per week) - weekly fee   |   $30.00  |");
        System.out.println("| Elite (2 sessions per week) - weekly fee          |   $35.00  |");
        System.out.println("| Private tuition per hour - weekly 5 hrs. max      |   $9.00   |");
        System.out.println("| Competition entry fee - per competition           |   $22.00  |");
        System.out.println(" ---------------------------------------------------------------");
        System.out.println();
        System.out.println(" ---------------------------------------------------------------");
        System.out.println("|                    Weight Categories                         |");
        System.out.println(" ---------------------------------------------------------------");
        System.out.println("| Categories               |  Upper Weight Limit (kg)          |");
        System.out.println("| Heavyweight              |   Unlimited (over 100)            |");
        System.out.println("| Light-Heavyweight        |   100 (max)                       |");
        System.out.println("| Middleweight             |   90  (max)                       |");
        System.out.println("| Light-Middleweight       |   81  (max)                       |");
        System.out.println("| Lightweight              |   73  (max)                       |");
        System.out.println("| Flyweight                |   66  (max)                       |");
        System.out.println(" ---------------------------------------------------------------");
        System.out.println();

        // ======================================================
        // Program Input
        // ======================================================

        // Create objects
        Plan plan = new Plan();
        Category category = new Category();

        // Athlete name
        System.out.print("Enter athlete name: ");
        plan.setName(register.nextLine());

        // Training plan
        while (true) {
            System.out.print("Enter training plan (Beginner, Intermediate, Elite): ");
            String trainingInput = register.nextLine();
            plan.setTrainingPlan(trainingInput);

            if (plan.getRank() != null) {
                break;
            } else {
                System.out.println("Invalid plan. Please try again.");
            }
        }

        // Weight input
        while (true) {
            try {
                System.out.print("Enter athlete's current weight (kg): ");
                double weight = register.nextDouble();
                if (weight > 0) {
                    plan.setWeight(weight);
                    break;
                } else {
                    System.out.println("Weight must be positive!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Numbers only.");
                register.next();
            }
        }
        register.nextLine(); // clear buffer

        // Category input
        while (true) {
            System.out.print("Enter competition weight category (Flyweight, Lightweight, Light-Middleweight, Middleweight, Light-Heavyweight, Heavyweight): ");
            String categoryInput = register.nextLine();
            category.setCategory(categoryInput);

            if (category.getDivisionOfUser() != null) {
                break;
            } else {
                System.out.println("Invalid category. Please try again.");
            }
        }

        // Competitions (only Intermediate/Elite)
        if (plan.getRank().equalsIgnoreCase("Intermediate") || plan.getRank().equalsIgnoreCase("Elite")) {
            while (true) {
                try {
                    System.out.print("Enter number of competitions entered this month: ");
                    int comps = register.nextInt();
                    if (comps >= 0) {
                        plan.setCompetition(comps);
                        break;
                    } else {
                        System.out.println("Invalid number.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Numbers only.");
                    register.next();
                }
            }
        } else {
            plan.setCompetition(0); // Beginner can't enter competitions
        }

        // Private Coaching (max 20 hours per month)
        while (true) {
            try {
                System.out.print("Enter hours of private coaching (Max 20): ");
                int coaching = register.nextInt();
                if (coaching < 0) {
                    System.out.println("Invalid!");
                } else if (coaching > 20) {
                    System.out.println("The max for a month is 20 hours.");
                } else {
                    plan.setPrivateCoaching(coaching);
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Numbers only.");
                register.next();
            }
        }

        // ======================================================
        // Program Output
        // ======================================================
        System.out.println("\n===== Monthly Summary for Athlete =====");
        System.out.println("Athlete: " + plan.getName());
        System.out.println("Training Plan: " + plan.getRank() + " ($" + String.format("%.2f", plan.getValue()) + ")");
        System.out.println("Weight: " + plan.getWeight() + " kg");
        System.out.println("Competition Category: " + category.getDivisionOfUser() + " (<= " +
                (category.getDivisionOfUserValue() == Double.MAX_VALUE ? "Unlimited" : category.getDivisionOfUserValue() + " kg") + ")");
        System.out.println("Competitions entered: " + plan.getCompetition() + " ($" +
                String.format("%.2f", plan.getCompetition() * 22.00) + ")");
        System.out.println("Private Coaching: " + plan.getPrivateCoaching() + " hrs ($" +
                String.format("%.2f", plan.getPrivateCoaching() * 9.00) + ")");

        // Total cost
        double totalCost = plan.getValue() + (plan.getCompetition() * 22.00) + (plan.getPrivateCoaching() * 9.00);
        System.out.println("TOTAL COST: $" + String.format("%.2f", totalCost));

        // Weight comparison
        if (plan.getWeight() <= category.getDivisionOfUserValue()) {
            System.out.println("Weight Status: ✅ Within category");
        } else {
            System.out.println("Weight Status: ⚠️ Above category limit");
        }

        register.close();
    }
}

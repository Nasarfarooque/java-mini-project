import java.util.ArrayList;
import java.util.Scanner;

class Workout {
    String exercise;
    int sets;
    int reps;

    Workout(String exercise, int sets, int reps) {
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
    }

    void displayWorkout() {
        System.out.println("Exercise: " + exercise);
        System.out.println("Sets: " + sets);
        System.out.println("Reps: " + reps);
        System.out.println("-------------------------");
    }
}

class Diet {
    String meal;
    int calories;

    Diet(String meal, int calories) {
        this.meal = meal;
        this.calories = calories;
    }

    void displayDiet() {
        System.out.println("Meal: " + meal);
        System.out.println("Calories: " + calories);
        System.out.println("-------------------------");
    }
}

public class GymWorkoutDietTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Workout> workouts = new ArrayList<>();
        ArrayList<Diet> diets = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== GYM WORKOUT & DIET TRACKER =====");
            System.out.println("1. Add Workout");
            System.out.println("2. View Workouts");
            System.out.println("3. Add Diet Plan");
            System.out.println("4. View Diet Plan");
            System.out.println("5. BMI Calculator");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Exercise Name: ");
                    String exercise = sc.nextLine();

                    System.out.print("Enter Number of Sets: ");
                    int sets = sc.nextInt();

                    System.out.print("Enter Number of Reps: ");
                    int reps = sc.nextInt();

                    workouts.add(new Workout(exercise, sets, reps));

                    System.out.println("Workout Added Successfully!");
                    break;

                case 2:

                    if (workouts.isEmpty()) {
                        System.out.println("No Workouts Added Yet.");
                    } else {
                        System.out.println("\n--- WORKOUT LIST ---");

                        for (Workout w : workouts) {
                            w.displayWorkout();
                        }
                    }

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Meal Name: ");
                    String meal = sc.nextLine();

                    System.out.print("Enter Calories: ");
                    int calories = sc.nextInt();

                    diets.add(new Diet(meal, calories));

                    System.out.println("Diet Plan Added Successfully!");
                    break;

                case 4:

                    if (diets.isEmpty()) {
                        System.out.println("No Diet Plans Added Yet.");
                    } else {

                        System.out.println("\n--- DIET PLAN LIST ---");

                        for (Diet d : diets) {
                            d.displayDiet();
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter Weight (kg): ");
                    double weight = sc.nextDouble();

                    System.out.print("Enter Height (meters): ");
                    double height = sc.nextDouble();

                    double bmi = weight / (height * height);

                    System.out.printf("Your BMI is: %.2f\n", bmi);

                    if (bmi < 18.5) {
                        System.out.println("Category: Underweight");
                    } else if (bmi < 24.9) {
                        System.out.println("Category: Normal Weight");
                    } else if (bmi < 29.9) {
                        System.out.println("Category: Overweight");
                    } else {
                        System.out.println("Category: Obese");
                    }

                    break;

                case 6:

                    System.out.println("Thank You for Using Gym Workout & Diet Tracker!");
                    break;

                default:

                    System.out.println("Invalid Choice. Please Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}

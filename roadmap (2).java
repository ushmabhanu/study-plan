//problem statement: To create a java programfor preparing a road map ,user profile, recommendation system and study plan for an user 
import java.util.*;

public class StudyPlanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // USER PROFILE
        System.out.println("----- USER PROFILE -----");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your learning goal (Java/Python/Web): ");
        String goal = sc.nextLine();

        System.out.print("Enter your skill level (Beginner/Intermediate/Advanced): ");
        String level = sc.nextLine();

        System.out.print("Enter study hours per day: ");
        int hours = sc.nextInt();

        System.out.println("\n----- USER DETAILS -----");
        System.out.println("Name: " + name);
        System.out.println("Goal: " + goal);
        System.out.println("Skill Level: " + level);
        System.out.println("Study Hours Per Day: " + hours);

        // ROADMAP
        System.out.println("\n----- ROADMAP -----");

        if(goal.equalsIgnoreCase("Java")) {

            String[] roadmap = {
                    "Java Basics",
                    "Control Statements",
                    "Arrays & Strings",
                    "Object Oriented Programming",
                    "Data Structures",
                    "Mini Projects"
            };

            for(String topic : roadmap) {
                System.out.println(topic);
            }
        }

        else if(goal.equalsIgnoreCase("Python")) {

            String[] roadmap = {
                    "Python Basics",
                    "Data Types",
                    "Loops and Functions",
                    "OOP in Python",
                    "Libraries (NumPy, Pandas)",
                    "Projects"
            };

            for(String topic : roadmap) {
                System.out.println(topic);
            }
        }

        else if(goal.equalsIgnoreCase("Web")) {

            String[] roadmap = {
                    "HTML",
                    "CSS",
                    "JavaScript",
                    "Frontend Framework (React)",
                    "Backend Development",
                    "Full Stack Project"
            };

            for(String topic : roadmap) {
                System.out.println(topic);
            }
        }

        // RECOMMENDATION SYSTEM
        System.out.println("\n----- RECOMMENDATION -----");

        if(level.equalsIgnoreCase("Beginner")) {
            System.out.println("Start with basic concepts and practice simple programs daily.");
        }

        else if(level.equalsIgnoreCase("Intermediate")) {
            System.out.println("Focus on data structures and build small projects.");
        }

        else if(level.equalsIgnoreCase("Advanced")) {
            System.out.println("Work on real-world applications and advanced frameworks.");
        }

        // STUDY PLAN
        System.out.println("\n----- STUDY PLAN -----");

        System.out.println("Week 1 : Fundamentals");
        System.out.println("Week 2 : Practice Programs");
        System.out.println("Week 3 : Advanced Concepts");
        System.out.println("Week 4 : Mini Project");

        System.out.println("\nDaily Study Time: " + hours + " hours");

        sc.close();
    }
}
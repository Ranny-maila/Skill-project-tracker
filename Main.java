import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Skill> skills = new ArrayList<>();
        ArrayList<Project> projects = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== SkillSync System =====");
            System.out.println("1. Add Skill");
            System.out.println("2. View Skills");
            System.out.println("3. Add Project");
            System.out.println("4. View Projects");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter skill name: ");
                    String skillName = input.nextLine();

                    System.out.print("Enter level (Beginner/Intermediate/Advanced): ");
                    String level = input.nextLine();

                    skills.add(new Skill(skillName, level));
                    System.out.println("Skill added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Skills List ---");
                    if (skills.isEmpty()) {
                        System.out.println("No skills found.");
                    } else {
                        for (Skill s : skills) {
                            s.displaySkill();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter project title: ");
                    String projectTitle = input.nextLine();

                    System.out.print("Enter status (In Progress/Completed): ");
                    String status = input.nextLine();

                    projects.add(new Project(projectTitle, status));
                    System.out.println("Project added successfully!");
                    break;

                case 4:
                    System.out.println("\n--- Projects List ---");
                    if (projects.isEmpty()) {
                        System.out.println("No projects found.");
                    } else {
                        for (Project p : projects) {
                            p.displayProject();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting system... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        input.close();
    }
}

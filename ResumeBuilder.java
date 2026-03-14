import java.util.*;

public class ResumeBuilder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Resume resume = new Resume();

        System.out.println("Enter Personal Details");
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        resume.setPersonalDetails(
            new PersonalDetails(name, email, phone, address)
        );

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Education");
            System.out.println("2. Add Experience");
            System.out.println("3. Add Skill");
            System.out.println("4. Display Resume");
            System.out.println("5. Save to Text File");
            System.out.println("6. Generate PDF");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Degree: ");
                    String degree = sc.nextLine();

                    System.out.print("College: ");
                    String college = sc.nextLine();

                    System.out.print("Year: ");
                    int year = sc.nextInt();

                    System.out.print("Percentage: ");
                    double percentage = sc.nextDouble();
                    sc.nextLine();

                    resume.addEducation(
                        new Education(degree, college, year, percentage)
                    );
                    break;

                case 2:
                    System.out.print("Company: ");
                    String company = sc.nextLine();

                    System.out.print("Role: ");
                    String role = sc.nextLine();

                    System.out.print("Duration: ");
                    String duration = sc.nextLine();

                    resume.addExperience(
                        new Experience(company, role, duration)
                    );
                    break;

                case 3:
                    System.out.print("Enter Skill: ");
                    resume.addSkill(sc.nextLine());
                    break;

                case 4:
                    resume.displayResume();
                    break;

                case 5:
                    resume.saveToTextFile();
                    break;
                case 6:
                    resume.generatePDF();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);

        sc.close();
    }
}
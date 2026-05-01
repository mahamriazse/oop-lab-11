import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student info
        System.out.print("Enter student full name: ");
        String name = sc.nextLine();

        System.out.print("Enter student ID: ");
        String id = sc.nextLine();

        // File with student's name
        String path = System.getProperty("user.home") + "/Desktop/" + name + ".txt";

        // PF marks
        System.out.print("Enter PF Theory marks: ");
        int pfTheory = sc.nextInt();

        System.out.print("Enter PF Lab marks: ");
        int pfLab = sc.nextInt();
        sc.nextLine();

        //  Course registration
        ArrayList<String> courses = new ArrayList<>();
        int totalCredits = 0;

        System.out.println("Enter courses (type 'done' to stop):");

        while (true) {
            String course = sc.nextLine();

            if (course.equalsIgnoreCase("done")) {
                break;
            }

            // Each course = 3 credit hours
            if (totalCredits + 3 > 15) {
                System.out.println("Cannot add more courses (limit 15 credit hours)");
                break;
            }

            // Check for OOP eligibility
            if (course.equalsIgnoreCase("OOP Lab") || course.equalsIgnoreCase("OOP Theory")) {

                if (pfTheory >= 50 && pfLab >= 50) {
                    courses.add(course);
                    totalCredits += 3;
                    System.out.println(course + " added.");
                } else {
                    System.out.println("You are not eligible for " + course);
                }

            } else {
                courses.add(course);
                totalCredits += 3;
                System.out.println(course + " added.");
            }
        }

        // Write to file
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(path));

            bw.write("Name: " + name);
            bw.newLine();
            bw.write("ID: " + id);
            bw.newLine();
            bw.write("Courses Registered:");
            bw.newLine();

            for (String c : courses) {
                bw.write("- " + c);
                bw.newLine();
            }

            bw.write("Total Credit Hours: " + totalCredits);

            bw.close();
            System.out.println("Data saved to file.");

            // Read from file
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;

            System.out.println("File Content");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
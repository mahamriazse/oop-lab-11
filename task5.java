import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Create the file
        File file = new File("Confidential.txt");
        try {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred during file creation.");
            e.printStackTrace();
            return;
        }

        // 2. Get user designation
        System.out.print("Enter designation (Faculty/Student): ");
        String designation = sc.nextLine();

        // 3. Assign Permissions
        if (designation.equalsIgnoreCase("Faculty")) {
            // Give RWX (Read, Write, Execute)
            file.setReadable(true);
            file.setWritable(true);
            file.setExecutable(true);
            System.out.println("Permissions set for Faculty: RWX");
        }
        else if (designation.equalsIgnoreCase("Student")) {
            // Give only Read, revoke others
            file.setReadable(true);
            file.setWritable(false);
            file.setExecutable(false);
            System.out.println("Permissions set for Student: Read-only");
        }
        else {
            System.out.println("Unknown designation. No changes made.");
        }

        // 4. Show Access Rights' status
        System.out.println(" Access Rights Status ");
        System.out.println("File Path: " + file.getAbsolutePath());
        System.out.println("Readable:   " + (file.canRead() ? "YES" : "NO"));
        System.out.println("Writable:   " + (file.canWrite() ? "YES" : "NO"));
        System.out.println("Executable: " + (file.canExecute() ? "YES" : "NO"));

        sc.close();
    }
}
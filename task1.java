import java.io.*;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Scanner;

public class task1 {


    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);


        System.out.println("how many things u want to enter");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("enter item " + (i + 1) + " in the list");
            list.add(sc.nextLine());

            System.out.println(list);

        }

        String desktopPath = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "data.txt";

        File file = new File("data.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String item : list) {
                bw.write(item);
                bw.newLine();
            }
            System.out.println("data successfully written to Desktop");
        } catch (IOException e) {
            System.out.println("An error occurred during writing: " + e.getMessage());
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file))){

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        }
        catch (IOException e) {
            System.out.println("An error occurred during reading: " + e.getMessage());
        }

        if (file.delete()) {
            System.out.println("File 'data.txt' has been deleted from Desktop.");
        } else {
            System.out.println("Failed to delete the file.");
        }

        sc.close();
    }
}
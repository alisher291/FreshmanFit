import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FreshmanFit {
    public static void main(String[] args) {
        System.out.println("FreshmanFit helps freshmen find internships.");

        try {
            ArrayList<String[]> internships = loadInternships("data/internships.csv");
            Scanner input = new Scanner(System.in);

            System.out.print("Graduation year: ");
            String year = input.nextLine().trim();
            while (!year.matches("[0-9]{4}")) {
                System.out.print("Enter a four-digit graduation year: ");
                year = input.nextLine().trim();
            }

            System.out.print("Field of interest: ");
            String field = input.nextLine().trim();
            while (field.isEmpty()) {
                System.out.print("Enter a field of interest: ");
                field = input.nextLine().trim();
            }

            int matches = 0;
            for (String[] internship : internships) {
                boolean yearMatches = containsValue(internship[2], year);
                boolean fieldMatches = containsValue(internship[3], field);
                if (yearMatches && fieldMatches) {
                    matches++;
                    System.out.println();
                    System.out.println(internship[0] + " — " + internship[1]);
                    System.out.println("Apply: " + internship[4]);
                }
            }

            System.out.println();
            if (matches == 0) {
                System.out.println("No internships match your graduation year and field.");
            } else {
                System.out.println("Matching internships: " + matches);
            }
        } catch (IOException e) {
            System.out.println("Could not read data/internships.csv");
        }
    }

    static ArrayList<String[]> loadInternships(String filename) throws IOException {
        ArrayList<String[]> rows = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            reader.readLine(); // Skip the column names.
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    rows.add(line.split(",", -1));
                }
            }
        }
        return rows;
    }

    static boolean containsValue(String cell, String answer) {
        for (String value : cell.split(";")) {
            if (value.trim().equalsIgnoreCase(answer)) {
                return true;
            }
        }
        return false;
    }
}
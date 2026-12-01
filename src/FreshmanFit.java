import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class FreshmanFit {
    private static final Path EXPORT_FILE = Path.of("freshmanfit-results.csv");

    public static void main(String[] args) {
        boolean exportRequested = args.length == 1 && args[0].equals("--export");
        if (args.length > 0 && !exportRequested) {
            System.err.println("Usage: java -cp build FreshmanFit [--export]");
            System.exit(2);
        }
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

            ArrayList<String[]> matches = new ArrayList<>();
            for (String[] internship : internships) {
                boolean yearMatches = containsValue(internship[2], year);
                boolean fieldMatches = containsValue(internship[3], field);
                if (yearMatches && fieldMatches) {
                    matches.add(internship);
                    System.out.println();
                    System.out.println(internship[0] + " — " + internship[1]);
                    System.out.println("Apply: " + internship[4]);
                }
            }

            System.out.println();
            if (matches.isEmpty()) {
                System.out.println("No internships match your graduation year and field.");
            } else {
                System.out.println("Matching internships: " + matches.size());
            }

            if (exportRequested) {
                try {
                    exportMatches(matches);
                    System.out.println("Saved search results to " + EXPORT_FILE);
                } catch (IOException e) {
                    System.err.println("Could not write " + EXPORT_FILE + ": " + e.getMessage());
                    System.exit(1);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read data/internships.csv");
        }
    }

    static ArrayList<String[]> loadInternships(String filename) throws IOException {
        ArrayList<String[]> rows = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            reader.readLine(); // The header isn't an internship, so it shouldn't be searched.
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    // Keep an empty final column so a row ending in a comma still has a link field.
                    rows.add(line.split(",", -1));
                }
            }
        }
        return rows;
    }

    static boolean containsValue(String cell, String answer) {
        // "statistics" should match "Statistics", but a partial entry like "Stat" shouldn't.
        for (String value : cell.split(";")) {
            if (value.trim().equalsIgnoreCase(answer)) {
                return true;
            }
        }
        return false;
    }

    static void exportMatches(ArrayList<String[]> matches) throws IOException {
        // Each export replaces the previous search. With no matches, only the header should remain.
        try (BufferedWriter writer = Files.newBufferedWriter(EXPORT_FILE)) {
            writer.write("title,company,graduation_years,fields,application_url");
            writer.newLine();
            for (String[] match : matches) {
                writer.write(String.join(",", match));
                writer.newLine();
            }
        }
    }
}

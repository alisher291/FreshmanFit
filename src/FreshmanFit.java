import java.io.*;
import java.util.ArrayList;

public class FreshmanFit {
    public static void main(String[] args) {
        System.out.println("FreshmanFit helps freshmen find internships.");

        try {
            int count = loadInternships("data/internships.csv").size();
            System.out.println("Loaded " + count + " internships.");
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
}
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<String> employees = new HashSet<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader("src/employes.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                employees.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
            return;
        }

        System.out.println("Collection size: " + employees.size());

        for (String employee : employees) {
            System.out.println(employee);
        }

        System.out.println(employees.contains("John Smith"));
    }
}

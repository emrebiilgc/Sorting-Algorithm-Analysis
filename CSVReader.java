import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public static void main(String[] args) {
        String csvFile = "TrafficFlowDataset.csv";
        String line;
        String csvSplitBy = ",";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            line = br.readLine();
            if (line != null) {
                String[] headers = line.split(csvSplitBy);
                System.out.println("Headers: " + String.join(", ", headers));
            }

            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                System.out.println("Flow ID: " + data[0] + ", Timestamp: " + data[1] + ", Flow Duration: " + data[2]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
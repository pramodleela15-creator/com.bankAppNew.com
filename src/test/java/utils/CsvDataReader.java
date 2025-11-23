package utils;

import com.opencsv.CSVReader;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvDataReader {

    public static List<String[]> getCsvData(String filePath) {
        List<String[]> data = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] row;
            boolean headerSkipped = false;

            while ((row = reader.readNext()) != null) {
                if (!headerSkipped) {
                    headerSkipped = true;
                    continue; // skip header
                }
                data.add(row);
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to read CSV file: " + filePath, e);
        }
        return data;
    }
}

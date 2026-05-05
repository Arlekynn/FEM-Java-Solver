package pl.mamcarz.fem.io;

import pl.mamcarz.fem.model.GlobalData;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DataReader {

    public GlobalData readData(String filePath) {
        Map<String, String> dataMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Splitujemy po przecinku i usuwamy białe znaki
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    dataMap.put(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Błąd podczas odczytu pliku: " + e.getMessage());
            return null;
        }

        // Mapowanie danych na obiekt pl.mamcarz.fem.model.GlobalData
        return new GlobalData(
                Double.parseDouble(dataMap.get("H")),
                Double.parseDouble(dataMap.get("W")),
                Integer.parseInt(dataMap.get("nH")),
                Integer.parseInt(dataMap.get("nW")),
                Double.parseDouble(dataMap.get("K")),
                Double.parseDouble(dataMap.get("C")),
                Double.parseDouble(dataMap.get("Rho")),
                Double.parseDouble(dataMap.get("Time")),
                Double.parseDouble(dataMap.get("Step")),
                Double.parseDouble(dataMap.get("TAmb")),
                Double.parseDouble(dataMap.get("Alpha")),
                Double.parseDouble(dataMap.get("T0"))
        );
    }
}
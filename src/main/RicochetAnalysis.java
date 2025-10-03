package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

//this class should parse csv file and give me insights
public class RicochetAnalysis {

    private String csvFilePath = "data\\PayoutHistory2025-10-03_07_41_10.csv";
    private List<saleData> sales;
    private Map<String, Integer> saleMap;

    public RicochetAnalysis() {
        sales = new ArrayList<saleData>();
        saleMap = new HashMap<>();
        scanDoc();
        filterData();
        giveInsights();
    }

    private void scanDoc() {
        try (Scanner scanner = new Scanner(new File(csvFilePath))) {
            scanner.useDelimiter("\n"); // read line by line
            int lineNumber = 0;
            while (scanner.hasNext()) {
                String line = scanner.next();
                lineNumber++;
                if (lineNumber == 1)
                    continue;
                String[] values = line.split(",");
                saleData currentData = new saleData();
                for (int i = 0; i < values.length; i++) {
                    try {
                        currentData.addData(i, values[i]);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number at index " + i + ": " + values[i] + lineNumber);
                    }
                }
                sales.add(currentData);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    // filters data to only include data starting with U
    private void filterData() {
        Iterator<saleData> it = sales.iterator();
        while (it.hasNext()) {
            saleData sale = it.next();
            if (sale.getItem() == null || sale.getItem().charAt(0) != 'U') {
                it.remove();
            }
        }
    }

    private void giveInsights() {
        for (saleData sale : sales) {
            String nameOfSale = sale.getItem();
            if (!saleMap.keySet().contains(nameOfSale)) {
                saleMap.put(sale.getItem(), 1);
            } else {
                int x = saleMap.get(nameOfSale);
                x++;
                saleMap.remove(nameOfSale);
                saleMap.put(sale.getItem(), x);
            }
        }
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(saleMap.entrySet());

        // sort descending by value
        sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // print
        for (Map.Entry<String, Integer> entry : sortedEntries) {
            System.out.println(entry.getKey() + "has " + entry.getValue() + " sales ");
        }
    }
}

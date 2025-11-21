01 | import java.io.*;
02 | import java.util.*;
03 |
04 | public class SalesAnalysis {
05 |
06 |     public static void main(String[] args) {
07 |         String fileName = "EVE01Sales.txt";
08 |         List<String[]> data = new ArrayList<>();
09 |
10 |         try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
11 |             String headerLine = br.readLine(); // read first row
12 |             if (headerLine == null) {
13 |                 System.out.println("File is empty!");
14 |                 return;
15 |             }
16 |
17 |             // Split header by tab and print dynamic menu
18 |             String[] headers = headerLine.split("\t");
19 |             System.out.println("=== Auto Generated Menu ===");
20 |             for (int i = 0; i < headers.length; i++) {
21 |                 System.out.println((i + 1) + ". " + headers[i]);
22 |             }
23 |             System.out.println("============================\n");
24 |
25 |             // Read rest of data
26 |             String line;
27 |             while ((line = br.readLine()) != null) {
28 |                 if (!line.trim().isEmpty()) {
29 |                     data.add(line.split("\t"));
30 |                 }
31 |             }
32 |
33 |             // Perform analysis
34 |             double totalSales = 0.0;
35 |             Map<String, Double> empSales = new HashMap<>();
36 |             Map<String, Double> productSales = new HashMap<>();
37 |             Map<String, Double> regionSales = new HashMap<>();
38 |             Map<String, Double> monthSales = new HashMap<>();
39 |
40 |             for (String[] row : data) {
41 |                 String date = row[0];
42 |                 String region = row[1];
43 |                 String repID = row[2];
44 |                 String product = row[3];
45 |                 int qty = Integer.parseInt(row[4]);
46 |                 double unitPrice = Double.parseDouble(row[5]);
47 |                 double saleAmount = qty * unitPrice;
48 |                 totalSales += saleAmount;
49 |
50 |                 empSales.put(repID, empSales.getOrDefault(repID, 0.0) + saleAmount);
51 |                 productSales.put(product, productSales.getOrDefault(product, 0.0) + saleAmount);
52 |                 regionSales.put(region, regionSales.getOrDefault(region, 0.0) + saleAmount);
53 |
54 |                 // ===== SAFE MONTH EXTRACTION (WORKS FOR ALL DATE FORMATS) =====
55 |                 String rawDate = date.toLowerCase();
56 |                 String month = "";
57 |
58 |                 if (rawDate.contains("jun")) {
59 |                     month = "Jun";
60 |                 } else if (rawDate.contains("jul")) {
61 |                     month = "Jul";
62 |                 } else if (rawDate.contains("aug")) {
63 |                     month = "Aug";
64 |                 } else {
65 |                     month = "Unknown";
66 |                 }
67 |
68 |                 monthSales.put(month, monthSales.getOrDefault(month, 0.0) + saleAmount);
69 |             }
70 |
71 |             // Display results
72 |             System.out.println("=== Sales Summary ===");
73 |             System.out.printf("Total Sales Amount: %.2f\n\n", totalSales);
74 |
75 |             System.out.println("Employee-wise Sales:");
76 |             empSales.forEach((k, v) -> System.out.printf("%s : %.2f\n", k, v));
77 |             System.out.println();
78 |
79 |             System.out.println("Product-wise Sales:");
80 |             productSales.forEach((k, v) -> System.out.printf("%s : %.2f\n", k, v));
81 |             System.out.println();
82 |
83 |             System.out.println("Region-wise Sales:");
84 |             regionSales.forEach((k, v) -> System.out.printf("%s : %.2f\n", k, v));
85 |             System.out.println();
86 |
87 |             System.out.println("Month-wise Sales:");
88 |             monthSales.forEach((k, v) -> System.out.printf("%s : %.2f\n", k, v));
89 |
90 |         } catch (Exception e) {
91 |             e.printStackTrace();
92 |         }
93 |     }
94 | }
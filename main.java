import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        String path = "starter/data/golden_cases.csv";

        List<String> refused = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        int accepted = 0;
        int ok = 0;

        BufferedReader br = Files.newBufferedReader(Paths.get(path));

        String header = br.readLine();
        String[] head = header.split(",");

        int status = 1;
        int litre = 2;
        int rate = 3;
        int amount = 4;
        int why = 5;

        String line;

        while ((line = br.readLine()) != null) {

            if (line.trim().isEmpty())
                continue;

            String[] row = line.split(",");

            String id = row[0];
            String st = row[status].trim();

            if (!st.equals("ACCEPTED")) {
                refused.add(id + " | " + st + " | " + row[why]);
                continue;
            }

            BigDecimal litres = new BigDecimal(row[litre]);
            BigDecimal price = new BigDecimal(row[rate]);

            BigDecimal mine = litres.multiply(price)
                    .setScale(2, RoundingMode.HALF_UP);

            BigDecimal expected = new BigDecimal(row[amount]);

            boolean same = mine.compareTo(expected) == 0;

            System.out.println(id + " | Mine: " + mine
                    + " | Expected: " + expected
                    + " | " + (same ? "OK" : "WRONG"));

            accepted++;

            if (same)
                ok++;

            total = total.add(mine);
        }

        br.close();

        System.out.println("\nRefused Milk:");

        for (String r : refused) {
            System.out.println(r);
        }

        System.out.println("\nAccepted Rows: " + accepted);
        System.out.println("OK: " + ok);

        System.out.println("Total Amount: " +
                total.setScale(2, RoundingMode.HALF_UP));
    }
}

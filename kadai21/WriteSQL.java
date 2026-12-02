import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WriteSQL {
    public static void main(String[] args) {
        String[] lines = {
            "(1)",
            "SELECT * FROM Stock;",
            "",
            "(2)",
            "SELECT gno, gname, price FROM Goods WHERE price >= 100 AND price <= 300;",
            "",
            "(3)",
            "SELECT gno, gname, price, color FROM Goods WHERE gname = 'eraser';",
            "",
            "(4)",
            "SELECT gno, gname, price FROM Goods ORDER BY price DESC;",
            "",
            "(5)",
            "SELECT Goods.gno, Stock.gno, Stock.sno, Supplier.sno, Goods.gname, Supplier.sname, Stock.qty",
            "FROM Goods, Stock, Supplier",
            "WHERE Goods.gno = Stock.gno AND Stock.sno = Supplier.sno;"
        };

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get("SQL1.txt"), StandardCharsets.UTF_8)) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Success.");
        } catch (IOException e) {
            System.err.println("Failed: " + e.getMessage());
        }
    }
}
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WriteSQL {
    public static void main(String[] args) {
        String[] lines = {
            "(1)",
            "SELECT Stock.sno, Stock.gno, Goods.gname, Goods.price, Stock.qty Goods.price * Stock.qty AS sales",
            "FROM Goods, Stock",
            "WHERE Goods.gno = Stock.gno;",
            "",
            "(2)",
            "SELECT Stock.gno, Stock.qty, Stock.sno, Goods.gname, Goods.price",
            "FROM Goods, Stock",
            "WHERE Goods.gno = Stock.gno",
            "ORDER BY Stock.gno ASC, Stock.qty DESC, Stock.sno ASC;",
            "",
            "(3)",
            "SELECT Goods.gno, Stock.sno, Goods.gname, Goods.price, Stock.qty, Supplier.priority",
            "FROM Goods, Stock, Supplier",
            "WHERE Goods.gno = Stock.gno",
            "  AND Stock.sno = Supplier.sno",
            "  AND Supplier.priority > 10",
            "  AND Stock.qty <= 2;",
            "",
            "(4)",
            "SELECT p1.pname, p2.pname, p3.pname",
            "FROM person p1, person p2, person p3",
            "WHERE p2.parent = p1.pno AND p3.parent = p2.pno;",
            "",
            "(5)",
            "SELECT gno, gname, price",
            "FROM Goods",
            "WHERE price > (SELECT price FROM Goods WHERE gno = 'G1');"
        };

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get("SQL1adv.txt"), StandardCharsets.UTF_8)) {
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
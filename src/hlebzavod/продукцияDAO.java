package hlebzavod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class продукцияDAO {
    public List<продукция> getAll() {
        List<продукция> list = new ArrayList<>();
        String sql = "SELECT * FROM продукция";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new продукция(
                    rs.getInt("id_продукции"),
                    rs.getString("вес"),
                    rs.getString("название"),
                    rs.getDouble("цена")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
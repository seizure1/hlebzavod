package hlebzavod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class сырьеDAO {
    public List<сырье> getAll() {
        List<сырье> list = new ArrayList<>();
        String sql = "SELECT * FROM сырье";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new сырье(
                    rs.getInt("id_сырья"),
                    rs.getString("название"),
                    rs.getDouble("вес"),
                    rs.getDouble("цена")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
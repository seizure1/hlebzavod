package hlebzavod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class цехDAO {
    public List<цех> getAll() {
        List<цех> list = new ArrayList<>();
        String sql = "SELECT * FROM цех";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new цех(
                    rs.getInt("id_цеха"),
                    rs.getString("название"),
                    rs.getString("тип_продукции")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
package hlebzavod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class сотрудникDAO {
    public List<сотрудник> getAll() {
        List<сотрудник> list = new ArrayList<>();
        String sql = "SELECT * FROM сотрудник";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new сотрудник(
                    rs.getInt("id_сотрудника"),
                    rs.getInt("id_должности"),
                    rs.getInt("id_цеха"),
                    rs.getString("фамилия"),
                    rs.getString("имя"),
                    rs.getString("отчество"),
                    rs.getString("телефон")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
package hlebzavod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class РасходСырьяDAO {
    
    public List<Object[]> getAll() {
        List<Object[]> list = new ArrayList<>();
        
        String sql = "SELECT r.id_Расхода, s.название, r.норма_расхода, r.количество, r.брак " +
                     "FROM расход_сырья r " +
                     "LEFT JOIN сырье s ON r.id_сырья = s.id_сырья";
                     
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id_Расхода"),
                    rs.getString("название"),
                    rs.getInt("норма_расхода"),
                    rs.getInt("количество"),
                    rs.getInt("брак")
                });
            }
        } catch (SQLException e) {
            System.out.println("ОШИБКА В РАСХОДЕ: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }
}
package hlebzavod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class учетDAO {
    public List<Object[]> getAll() {
        List<Object[]> list = new ArrayList<>();
        
        String sql = "SELECT u.id_учета, p.название AS prod_name, c.название AS ceh_name, " +
                     "u.качество_продукции, u.дата_операции, u.стоимость, u.остаток " +
                     "FROM учет u " +
                     "LEFT JOIN продукция p ON u.id_продукции = p.id_продукции " +
                     "LEFT JOIN цех c ON u.id_цеха = c.id_цеха";
                     
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id_учета"),
                    rs.getString("prod_name"),
                    rs.getString("ceh_name"),
                    rs.getString("качество_продукции"),
                    rs.getDate("дата_операции"),
                    rs.getDouble("стоимость"),
                    rs.getString("остаток")
                });
            }
        } catch (SQLException e) {
            System.out.println("ОШИБКА В УЧЕТЕ: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }
}
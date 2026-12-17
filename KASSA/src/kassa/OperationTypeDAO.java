package kassa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class OperationTypeDAO {
	public List<OperationType> getAllTypes() {
        List<OperationType> list = new ArrayList<>();
        String sql = "SELECT * FROM operation_types";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new OperationType(rs.getInt("id_type"), rs.getString("name")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}

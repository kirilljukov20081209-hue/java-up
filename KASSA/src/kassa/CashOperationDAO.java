package kassa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CashOperationDAO {
	 public List<CashOperation> getAllOperations() {
	        List<CashOperation> list = new ArrayList<>();
	        String sql = "SELECT co.id_operation, co.amount, co.date, a.name AS article_name, " +
	                     "ot.name AS type_name, c.name AS counterparty_name " +
	                     "FROM cash_operations co " +
	                     "JOIN articles a ON co.id_article = a.id_article " +
	                     "JOIN operation_types ot ON a.id_type = ot.id_type " +
	                     "JOIN counterparties c ON co.id_counterparty = c.id_counterparty " +
	                     "ORDER BY co.date DESC";
	        try (Connection conn = Database.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new CashOperation(
	                        rs.getInt("id_operation"),
	                        rs.getDouble("amount"),
	                        rs.getString("date"),
	                        rs.getString("article_name"),
	                        rs.getString("type_name"),
	                        rs.getString("counterparty_name")
	                ));
	            }
	        } catch (SQLException e) { e.printStackTrace(); }
	        return list;
	    }
}

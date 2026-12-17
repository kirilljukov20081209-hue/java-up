package kassa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CounterpartyDAO {
	public List<Counterparty> getAllCounterparties() {
        List<Counterparty> list = new ArrayList<>();
        String sql = "SELECT * FROM counterparties";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Counterparty(rs.getInt("id_counterparty"), rs.getString("name"), rs.getString("inn")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}

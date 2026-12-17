package kassa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticleDAO {
	 public List<Article> getAllArticles() {
	        List<Article> list = new ArrayList<>();
	        String sql = "SELECT * FROM articles";
	        try (Connection conn = Database.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new Article(rs.getInt("id_article"), rs.getString("name"), rs.getInt("id_type")));
	            }
	        } catch (SQLException e) { e.printStackTrace(); }
	        return list;
	    }
}

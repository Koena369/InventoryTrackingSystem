import java.sql.*;

public class InventoryManager {
    public void addItem(String name, int quantity) {
        String sql = "INSERT INTO items (name, quantity) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, quantity);
            stmt.executeUpdate();
            System.out.println("Item added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void listItems() {
        String sql = "SELECT id, name, quantity FROM items";
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getInt("quantity"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateItem(int id, int newQuantity) {
        String sql = "UPDATE items SET quantity=? WHERE id=?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, newQuantity);
            stmt.setInt(2, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Item updated: ID " + id);
            } else {
                System.out.println("Item not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteItem(int id) {
        String sql = "DELETE FROM items WHERE id=?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Item deleted: ID " + id);
            } else {
                System.out.println("Item not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BooktrackerService {

    public void addUser(String name, int age, String gender) {
        ensureNameColumnExists();

        String sql = "INSERT INTO User (Name, age, gender) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, gender);
            pstmt.executeUpdate();

            System.out.println("User added successfully.");

        } catch (SQLException e) {
            System.out.println("Error adding user: " + e.getMessage());
        }
    }

    public void showReadingHabitsForUser(int userId) {
        ensureNameColumnExists();

        String sql = """
                SELECT u.userID, u.Name, u.age, u.gender,
                       r.habitID, r.book, r.pagesRead, r.submissionMoment
                FROM User u
                LEFT JOIN ReadingHabit r ON u.userID = r.userID
                WHERE u.userID = ?
                ORDER BY r.habitID
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("User ID: " + rs.getInt("userID"));
                System.out.println("Name: " + rs.getString("Name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Habit ID: " + rs.getInt("habitID"));
                System.out.println("Book: " + rs.getString("book"));
                System.out.println("Pages read: " + rs.getInt("pagesRead"));
                System.out.println("Submission moment: " + rs.getString("submissionMoment"));
                System.out.println("-----------------------------------");
            }

            if (!found) {
                System.out.println("No data found for this user.");
            }

        } catch (SQLException e) {
            System.out.println("Error reading user data: " + e.getMessage());
        }
    }

    public void changeBookTitle(String oldTitle, String newTitle) {
        String sql = "UPDATE ReadingHabit SET book = ? WHERE book = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newTitle);
            pstmt.setString(2, oldTitle);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) updated.");

        } catch (SQLException e) {
            System.out.println("Error updating book title: " + e.getMessage());
        }
    }

    public void deleteReadingHabit(int habitId) {
        String sql = "DELETE FROM ReadingHabit WHERE habitID = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, habitId);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Reading habit deleted.");
            } else {
                System.out.println("No row found with that habit ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting reading habit: " + e.getMessage());
        }
    }

    public void showMeanAge() {
        String sql = "SELECT AVG(age) AS meanAge FROM User";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Mean age of users: " + rs.getDouble("meanAge"));

        } catch (SQLException e) {
            System.out.println("Error calculating mean age: " + e.getMessage());
        }
    }

    public void countUsersForBook(String bookTitle) {
        String sql = """
                SELECT COUNT(DISTINCT userID) AS totalUsers
                FROM ReadingHabit
                WHERE book = ?
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, bookTitle);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("Total users for this book: " + rs.getInt("totalUsers"));

        } catch (SQLException e) {
            System.out.println("Error counting users for book: " + e.getMessage());
        }
    }

    public void showTotalPagesRead() {
        String sql = "SELECT SUM(pagesRead) AS totalPages FROM ReadingHabit";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Total pages read by all users: " + rs.getInt("totalPages"));

        } catch (SQLException e) {
            System.out.println("Error calculating total pages: " + e.getMessage());
        }
    }

    public void showUsersWhoReadMoreThanOneBook() {
        String sql = """
                SELECT COUNT(*) AS totalUsers
                FROM (
                    SELECT userID
                    FROM ReadingHabit
                    GROUP BY userID
                    HAVING COUNT(DISTINCT book) > 1
                )
                """;

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Users who read more than one book: " + rs.getInt("totalUsers"));

        } catch (SQLException e) {
            System.out.println("Error counting users: " + e.getMessage());
        }
    }

    public void ensureNameColumnExists() {
        try (Connection conn = DatabaseManager.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet columns = metaData.getColumns(null, null, "User", "Name");

            if (!columns.next()) {
                try (Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate("ALTER TABLE User ADD COLUMN Name TEXT");
                    stmt.executeUpdate("UPDATE User SET Name = 'User ' || userID WHERE Name IS NULL");
                    System.out.println("Name column added to User table.");
                }
            } else {
                System.out.println("Name column already exists.");
            }

        } catch (SQLException e) {
            System.out.println("Error checking/adding Name column: " + e.getMessage());
        }
    }
}

import java.sql.*;
import java.util.*;

public class ResultManager {
    private Connection conn;

    public ResultManager() throws SQLException {
        try {
            conn = DatabaseConnection.getConnection(); // Oracle connection
            createTable();
        } catch (SQLException e) {
            throw new SQLException("Database connection failed!", e);
        }
    }

    private void createTable() throws SQLException {
        String sql = "CREATE TABLE students (" +
                     "ROLL_NO NUMBER PRIMARY KEY, " +
                     "NAME VARCHAR2(100) NOT NULL, " +
                     "MARKS1 NUMBER, " +
                     "MARKS2 NUMBER, " +
                     "MARKS3 NUMBER)";
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 955) {
                // ORA-00955: name already exists → ignore
            } else {
                throw ex;
            }
        }
    }

    public void addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (ROLL_NO, NAME, MARKS1, MARKS2, MARKS3) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, s.getRoll());
            pstmt.setString(2, s.getName());
            pstmt.setInt(3, s.getM1());
            pstmt.setInt(4, s.getM2());
            pstmt.setInt(5, s.getM3());
            pstmt.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT ROLL_NO, NAME, MARKS1, MARKS2, MARKS3 FROM students";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("ROLL_NO"),
                    rs.getString("NAME"),
                    rs.getInt("MARKS1"),
                    rs.getInt("MARKS2"),
                    rs.getInt("MARKS3")
                );
                list.add(s);
            }
        }
        return list;
    }
}

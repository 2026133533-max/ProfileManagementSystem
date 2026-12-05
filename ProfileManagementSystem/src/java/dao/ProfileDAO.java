package dao;

import model.ProfileBean;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    private static final String URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Save a new profile
    public void insertProfile(ProfileBean p) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());
            ps.executeUpdate();
        }
    }

    // Get one profile by student ID (returns null if not found)
    public ProfileBean getProfile(String studentID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM Profile WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    // Get all profiles
    public List<ProfileBean> getAllProfiles() throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile ORDER BY name";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    // Convert one database row into a ProfileBean
    private ProfileBean mapRow(ResultSet rs) throws SQLException {
        return new ProfileBean(
                rs.getString("studentID"),
                rs.getString("name"),
                rs.getString("programme"),
                rs.getString("email"),
                rs.getString("hobbies"),
                rs.getString("introduction"));
    }
    
        // Search by student ID, name or programme (case-insensitive)
    public List<ProfileBean> searchProfiles(String keyword) throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile "
                   + "WHERE UPPER(studentID) LIKE ? OR UPPER(name) LIKE ? OR UPPER(programme) LIKE ? "
                   + "ORDER BY name";
        String pattern = "%" + keyword.trim().toUpperCase() + "%";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    // Update an existing profile (the student ID itself cannot change)
    public void updateProfile(ProfileBean p) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE Profile SET name = ?, programme = ?, email = ?, hobbies = ?, introduction = ? "
                   + "WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getProgramme());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getHobbies());
            ps.setString(5, p.getIntroduction());
            ps.setString(6, p.getStudentID());
            ps.executeUpdate();
        }
    }

    // Delete a profile by student ID
    public void deleteProfile(String studentID) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            ps.executeUpdate();
        }
    }
}
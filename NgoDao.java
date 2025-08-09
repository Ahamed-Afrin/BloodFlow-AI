package net.blood.jsp.jdbc.dao;
import java.sql.*;
import java.util.*;
import net.blood.jsp.jdbc.model.Ngo;

public class NgoDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/bloodbank";
    private String jdbcUsername = "root";
    private String jdbcPassword = "password";
    
    private static final String INSERT_NGO_SQL = "INSERT INTO ngos (name, email, phone, address, registration_number) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_NGO_BY_ID = "SELECT id, name, email, phone, address, registration_number FROM ngos WHERE id = ?";
    private static final String SELECT_ALL_NGOS = "SELECT * FROM ngos";
    private static final String DELETE_NGO_SQL = "DELETE FROM ngos WHERE id = ?";
    private static final String UPDATE_NGO_SQL = "UPDATE ngos SET name = ?, email = ?, phone = ?, address = ?, registration_number = ? WHERE id = ?";
    
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }
    
    public void insertNgo(Ngo ngo) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_NGO_SQL)) {
            preparedStatement.setString(1, ngo.getName());
            preparedStatement.setString(2, ngo.getEmail());
            preparedStatement.setString(3, ngo.getPhone());
            preparedStatement.setString(4, ngo.getAddress());
            preparedStatement.setString(5, ngo.getRegistrationNumber());
            preparedStatement.executeUpdate();
        }
    }
    
    public Ngo selectNgo(int id) {
        Ngo ngo = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_NGO_BY_ID)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            
            while (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String address = rs.getString("address");
                String registrationNumber = rs.getString("registration_number");
                ngo = new Ngo(id, name, email, phone, address, registrationNumber);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ngo;
    }
    
    public List<Ngo> selectAllNgos() {
        List<Ngo> ngos = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_NGOS)) {
            ResultSet rs = preparedStatement.executeQuery();
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String address = rs.getString("address");
                String registrationNumber = rs.getString("registration_number");
                ngos.add(new Ngo(id, name, email, phone, address, registrationNumber));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ngos;
    }
    
    public boolean deleteNgo(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_NGO_SQL)) {
            statement.setInt(1, id);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }
    
    public boolean updateNgo(Ngo ngo) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_NGO_SQL)) {
            statement.setString(1, ngo.getName());
            statement.setString(2, ngo.getEmail());
            statement.setString(3, ngo.getPhone());
            statement.setString(4, ngo.getAddress());
            statement.setString(5, ngo.getRegistrationNumber());
            statement.setFloat(6, ngo.getId());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }
}
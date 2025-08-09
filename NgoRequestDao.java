package net.blood.jsp.jdbc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import net.blood.jsp.jdbc.model.NgoRequest;

public class NgoRequestDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/blood";
    private String jdbcUsername = "root";
    private String jdbcPassword = "root";

    // Fix: Removed duplicate and null constants
    private static final String INSERT_REQUEST_SQL = "INSERT INTO ngo_requests (ngo_id, blood_type, quantity, urgency_level, request_date, status) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_REQUEST_BY_ID = "SELECT * FROM ngo_requests WHERE id = ?";
    private static final String SELECT_ALL_REQUESTS = "SELECT * FROM ngo_requests";
    private static final String UPDATE_REQUEST_STATUS = "UPDATE ngo_requests SET status = ? WHERE id = ?";
    private static final String SELECT_REQUESTS_BY_NGO = "SELECT * FROM ngo_requests WHERE ngo_id = ?";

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

    public void insertRequest(NgoRequest request) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_REQUEST_SQL)) {
            
            // Fix: Use setInt for ngoId instead of setFloat
            preparedStatement.setInt(1, request.getNgoId());
            preparedStatement.setString(2, request.getBloodType());
            preparedStatement.setInt(3, request.getQuantityRequested());
            preparedStatement.setString(4, request.getUrgencyLevel());
            
            // Fix: Convert LocalDateTime to Timestamp for database
            if (request.getRequestedAt() != null) {
                preparedStatement.setTimestamp(5, Timestamp.valueOf(request.getRequestedAt()));
            } else {
                preparedStatement.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
            }
            
            // Fix: Convert enum to string if needed
            if (request.getStatus() != null) {
                preparedStatement.setString(6, request.getStatus().toString());
            } else {
                preparedStatement.setString(6, "PENDING");
            }
            
            preparedStatement.executeUpdate();
        }
    }

    public List<NgoRequest> selectAllRequests() {
        List<NgoRequest> requests = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REQUESTS)) {
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                NgoRequest request = new NgoRequest();
                request.setId(rs.getInt("id"));
                request.setNgoId(rs.getInt("ngo_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setQuantityRequested(rs.getInt("quantity"));
                request.setUrgencyLevel(rs.getString("urgency_level"));
                
                // Fix: Convert Timestamp back to LocalDateTime
                Timestamp timestamp = rs.getTimestamp("request_date");
                if (timestamp != null) {
                    request.setRequestedAt(timestamp.toLocalDateTime());
                }
                
                // Convert string back to enum if using enum
                String statusStr = rs.getString("status");
                try {
                    request.setStatus(NgoRequest.RequestStatus.valueOf(statusStr));
                } catch (IllegalArgumentException e) {
                    // Handle case where status string doesn't match enum
                    request.setStatus(NgoRequest.RequestStatus.PENDING);
                }
                
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }
    
    public NgoRequest selectRequestById(int id) {
        NgoRequest request = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_REQUEST_BY_ID)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                request = new NgoRequest();
                request.setId(rs.getInt("id"));
                request.setNgoId(rs.getInt("ngo_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setQuantityRequested(rs.getInt("quantity"));
                request.setUrgencyLevel(rs.getString("urgency_level"));
                
                Timestamp timestamp = rs.getTimestamp("request_date");
                if (timestamp != null) {
                    request.setRequestedAt(timestamp.toLocalDateTime());
                }
                
                String statusStr = rs.getString("status");
                try {
                    request.setStatus(NgoRequest.RequestStatus.valueOf(statusStr));
                } catch (IllegalArgumentException e) {
                    request.setStatus(NgoRequest.RequestStatus.PENDING);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return request;
    }
    
    public List<NgoRequest> selectRequestsByNgo(int ngoId) {
        List<NgoRequest> requests = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_REQUESTS_BY_NGO)) {
            preparedStatement.setInt(1, ngoId);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                NgoRequest request = new NgoRequest();
                request.setId(rs.getInt("id"));
                request.setNgoId(rs.getInt("ngo_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setQuantityRequested(rs.getInt("quantity"));
                request.setUrgencyLevel(rs.getString("urgency_level"));
                
                Timestamp timestamp = rs.getTimestamp("request_date");
                if (timestamp != null) {
                    request.setRequestedAt(timestamp.toLocalDateTime());
                }
                
                String statusStr = rs.getString("status");
                try {
                    request.setStatus(NgoRequest.RequestStatus.valueOf(statusStr));
                } catch (IllegalArgumentException e) {
                    request.setStatus(NgoRequest.RequestStatus.PENDING);
                }
                
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }

    public boolean updateRequestStatus(int id, String status) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_REQUEST_STATUS)) {
            statement.setString(1, status);
            statement.setInt(2, id);
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    // Getter methods for SQL constants
    public static String getSelectRequestById() {
        return SELECT_REQUEST_BY_ID;
    }

    public static String getInsertRequestSql() {
        return INSERT_REQUEST_SQL;
    }

    public static String getSelectRequestsByNgo() {
        return SELECT_REQUESTS_BY_NGO;
    }
}
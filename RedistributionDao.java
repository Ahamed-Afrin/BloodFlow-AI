package net.blood.jsp.jdbc.dao;

import java.sql.*;
import java.util.*;
import net.blood.jsp.jdbc.model.RedistributionLog;

public class RedistributionDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/bloodbank";
    private String jdbcUsername = "root";
    private String jdbcPassword = "password";

    private static final String INSERT_REDISTRIBUTION_SQL = "INSERT INTO redistributions (source_bank_id, target_bank_id, blood_type, quantity, transfer_date, status) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL_REDISTRIBUTIONS = "SELECT * FROM redistributions";
    private static final String UPDATE_REDISTRIBUTION_STATUS = "UPDATE redistributions SET status = ? WHERE id = ?";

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

    public void insertRedistribution(RedistributionLog redistribution) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_REDISTRIBUTION_SQL)) {
            preparedStatement.setInt(1, redistribution.getSourceBankId());
            preparedStatement.setInt(2, redistribution.getTargetBankId());
            preparedStatement.setString(3, redistribution.getBloodType());
            preparedStatement.setInt(4, redistribution.getQuantity());
            preparedStatement.setDate(5, redistribution.getTransferDate());
            
            // Fix: Use setString instead of setStatus, and convert enum to string if needed
            if (redistribution.getStatus() != null) {
                preparedStatement.setString(6, redistribution.getStatus().toString());
            } else {
                preparedStatement.setString(6, "PENDING");
            }
            
            preparedStatement.executeUpdate();
        }
    }

    public List<RedistributionLog> selectAllRedistributions() {
        List<RedistributionLog> redistributions = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REDISTRIBUTIONS)) {
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                RedistributionLog redistribution = new RedistributionLog();
                redistribution.setId(rs.getInt("id"));
                redistribution.setSourceBankId(rs.getInt("source_bank_id"));
                redistribution.setTargetBankId(rs.getInt("target_bank_id"));
                redistribution.setBloodType(rs.getString("blood_type"));
                redistribution.setQuantity(rs.getInt("quantity"));
                redistribution.setTransferDate(rs.getDate("transfer_date"));
                
                // Convert string back to enum if using enum
                String statusStr = rs.getString("status");
                try {
                    redistribution.setStatus(RedistributionLog.RedistributionStatus.valueOf(statusStr));
                } catch (IllegalArgumentException e) {
                    // Handle case where status string doesn't match enum
                    redistribution.setStatus(RedistributionLog.RedistributionStatus.PENDING);
                }
                
                redistributions.add(redistribution);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return redistributions;
    }
    
    public boolean updateRedistributionStatus(int id, String status) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_REDISTRIBUTION_STATUS)) {
            statement.setString(1, status);
            statement.setInt(2, id);
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    public static String getUpdateRedistributionStatus() {
        return UPDATE_REDISTRIBUTION_STATUS;
    }
}

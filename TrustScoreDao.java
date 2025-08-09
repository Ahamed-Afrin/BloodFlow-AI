package net.blood.jsp.jdbc.dao;

import java.sql.*;
import java.util.*;
import net.blood.jsp.jdbc.model.TrustScoreLog;

public class TrustScoreDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/blood";
    private String jdbcUsername = "root";
    private String jdbcPassword = "root";
    
    private static final String INSERT_TRUST_SCORE_SQL = "INSERT INTO trust_scores (ngo_id, score, factors, last_updated) VALUES (?, ?, ?, ?)";
    private static final String SELECT_TRUST_SCORE_BY_NGO = "SELECT * FROM trust_scores WHERE ngo_id = ?";
    private static final String SELECT_ALL_TRUST_SCORES = "SELECT * FROM trust_scores";
    private static final String UPDATE_TRUST_SCORE = "UPDATE trust_scores SET score = ?, factors = ?, last_updated = ? WHERE ngo_id = ?";
    
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) 
        {
            e.printStackTrace();
        }
        return connection;
    }
    
    public void insertTrustScore(TrustScoreLog trustScore) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_TRUST_SCORE_SQL)) {
            preparedStatement.setInt(1, trustScore.getId());
            preparedStatement.setDouble(2, trustScore.getNewScore());
            preparedStatement.setString(3, trustScore.getFactors());
            preparedStatement.setTimestamp(4, trustScore.getLastUpdated());
            preparedStatement.executeUpdate();
        }
    }
    
    public TrustScoreLog getTrustScoreByNgo(int ngoId) {
        TrustScoreLog trustScore = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_TRUST_SCORE_BY_NGO)) {
            preparedStatement.setInt(1, ngoId);
            ResultSet rs = preparedStatement.executeQuery();
            
            if (rs.next()) {
                trustScore = new TrustScoreLog();
                trustScore.setId(rs.getInt("id"));
                trustScore.setId1(rs.getInt("ngo_id"));
                trustScore.setNewScore(rs.getDouble("score"));
                trustScore.setFactors(rs.getString("factors"));
                trustScore.setLastUpdated(rs.getTimestamp("last_updated"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trustScore;
    }
    
    public List<TrustScoreLog> getAllTrustScores() {
        List<TrustScoreLog> trustScores = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_TRUST_SCORES)) {
            ResultSet rs = preparedStatement.executeQuery();
            
            while (rs.next()) {
                TrustScoreLog trustScore = new TrustScoreLog();
                trustScore.setId(rs.getInt("id"));
                trustScore.setId1(rs.getInt("ngo_id"));
                trustScore.setNewScore(rs.getDouble("score"));
                trustScore.setFactors(rs.getString("factors"));
                trustScore.setLastUpdated(rs.getTimestamp("last_updated"));
                trustScores.add(trustScore);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trustScores;
    }
    
    public boolean updateTrustScore(TrustScoreLog trustScore) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_TRUST_SCORE)) {
            statement.setDouble(1, trustScore.getNewScore());
            statement.setString(2, trustScore.getFactors());
            statement.setTimestamp(3, trustScore.getLastUpdated());
            statement.setInt(4, trustScore.getId());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }
}
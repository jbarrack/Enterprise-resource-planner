package org.example;

import java.sql.*;
import java.time.LocalDate;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class PenaltyService {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/inventory";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root1";
    private static final int PENALTY_AMOUNT = 50;
    private static final double LOAN_PENALTY_RATE = 0.10;

    public static void main(String[] args) throws Exception{
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(()-> {
            try {
                applyPenalties();
            }
            catch (Exception e){
                System.out.print("Something went wrong!");
            }
        }, 1, 1, TimeUnit.DAYS);
    }

    private static void applyPenalties() throws SQLException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String checkSavingsQuery =("SELECT account_id, last_deposit_date FROM Savings");
            preparedStatement = connection.prepareStatement(checkSavingsQuery);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()){
                int accountId = rs.getInt("account_id");
                LocalDate lastDepositDate = rs.getDate("last_deposit_date").toLocalDate();
                double amount = rs.getDouble("deposit");
                if (lastDepositDate.isBefore(LocalDate.now().minusMonths(1))){
                    applySavingsPenalty(connection, accountId);
                }
            }
            System.out.println("Error trying to connect");
        } catch (Exception e) {
            String message = e.getLocalizedMessage();
            throw new RuntimeException(message);

        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            if (connection != null) connection.close();
             System.out.print("Connection closed!");
        }
    }

    private static void applySavingsPenalty(Connection connection, int accountId) throws SQLException {
        PreparedStatement preparedStatement;
        String updateQuery = "UPDATE savings_accounts SET balance = balance - ? WHERE account_id = ?";
        preparedStatement = connection.prepareStatement(updateQuery);
        preparedStatement.setInt(1, PENALTY_AMOUNT);
        preparedStatement.setInt(2, accountId);
        preparedStatement.executeUpdate();
        System.out.println("Applied savings penalty to account: " + accountId);
    }

    private static void applyLoanPenalty(Connection connection, int loanId, double monthlyRepayment) throws SQLException {
        double penalty = monthlyRepayment * LOAN_PENALTY_RATE;
        String updateQuery = "UPDATE loans SET outstanding_amount = outstanding_amount + ? WHERE loan_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(updateQuery)) {
            ps.setInt(1, loanId);
            ps.setDouble(2, penalty);
            ps.executeUpdate();
            System.out.println("Applied loan penalty to loan: " + loanId);
            System.out.println("Applied");
        }
    }
}

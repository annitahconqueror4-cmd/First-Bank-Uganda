package firstbank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseHelper {

    // Change this to your database location
    private static final String DB_PATH =
            "C:/Users/katon/OneDrive/Desktop/FirstBankUganda/FirstBankDB.accdb";

    private static final String CONN_STR =
            "jdbc:ucanaccess://" + DB_PATH;

    /**
     * Save account information into the database.
     */
    public static void saveAccount(String accountNumber,
                                   Account account,
                                   String bankEmail,
                                   String dob) throws Exception {

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            // Load UCanAccess driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

            // Open connection
            conn = DriverManager.getConnection(CONN_STR);

            String sql = "INSERT INTO Accounts "
                    + "(AccountNumber, FirstName, LastName, NIN, Email, "
                    + "BankEmail, Phone, DateOfBirth, AccountType, Branch, "
                    + "OpeningDeposit) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            ps = conn.prepareStatement(sql);

            ps.setString(1, accountNumber);
            ps.setString(2, account.getFirstName());
            ps.setString(3, account.getLastName());
            ps.setString(4, account.getNin());
            ps.setString(5, account.getEmail());
            ps.setString(6, bankEmail);
            ps.setString(7, account.getPhone());
            ps.setString(8, dob);
            ps.setString(9, account.getAccountTypeName());
            ps.setString(10, account.getBranch());
            ps.setDouble(11, account.getOpeningDeposit());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record saved successfully!");
            } else {
                System.out.println("Record not saved.");
            }

        } catch (ClassNotFoundException e) {
            throw new Exception(
                    "UCanAccess driver not found. Add all UCanAccess JAR files.",
                    e);
        } catch (SQLException e) {
            throw new Exception(
                    "Database error: " + e.getMessage(),
                    e);
        } finally {
            if (ps != null) {
                ps.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
    }
}
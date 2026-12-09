
package dao;

import database.DBConnection;
<<<<<<< HEAD
import model.User;

=======
>>>>>>> origin/main
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

<<<<<<< HEAD
public class userDAO {

    // REGISTER USER
    // Password is hashed before saving.
    public static boolean createUser(User user) {

        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

        String hashedPassword =
                PasswordUtil.hashPassword(user.getPassword());

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, user.getName());
                statement.setString(2, user.getEmail());
                statement.setString(3, hashedPassword);

                return statement.executeUpdate() > 0;
=======
import model.User;

public class userDAO {

    // REGISTER USER
    public static boolean createUser(User user) {
        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, user.getName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPassword());

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // LOGIN: BLOCKED USERS CANNOT LOGIN
    public boolean loginuser(String email, String password) {
        String sql = "SELECT id FROM users " +
                "WHERE email = ? AND password = ? " +
                "AND status <> 'BLOCKED'";

        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                return result.next();
>>>>>>> origin/main
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

<<<<<<< HEAD

    // AUTHENTICATE USER AND UPGRADE OLD PASSWORDS
    private static AuthResult authenticateUser(
            String email, String password) {

        String sql = "SELECT id, password, role FROM users " +
                "WHERE email = ? AND status <> 'BLOCKED'";

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, email);

                try (ResultSet result = statement.executeQuery()) {

                    if (!result.next()) {
                        return null;
                    }

                    int userId = result.getInt("id");
                    String storedPassword = result.getString("password");
                    String role = result.getString("role");

                    boolean validPassword;

                    // Check whether password is already BCrypt hashed.
                    if (storedPassword.startsWith("$2")) {

                        validPassword =
                                PasswordUtil.checkPassword(
                                        password, storedPassword);

                    } else {

                        // Support old plain-text passwords temporarily.
                        validPassword =
                                storedPassword.equals(password);

                        // Upgrade old password to BCrypt.
                        if (validPassword) {

                            String newHash =
                                    PasswordUtil.hashPassword(password);

                            String updateSql =
                                    "UPDATE users SET password = ? WHERE id = ?";

                            try (PreparedStatement updateStatement =
                                         connection.prepareStatement(updateSql)) {

                                updateStatement.setString(1, newHash);
                                updateStatement.setInt(2, userId);

                                updateStatement.executeUpdate();
                            }
                        }
                    }

                    if (!validPassword) {
                        return null;
                    }

                    return new AuthResult(userId, role);
=======
    // GET USER ID
    public int getUserId(String email, String password) {
        String sql = "SELECT id FROM users " +
                "WHERE email = ? AND password = ? " +
                "AND status <> 'BLOCKED'";

        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt("id");
>>>>>>> origin/main
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
<<<<<<< HEAD
            return null;
        }
    }


    // LOGIN
    public boolean loginuser(String email, String password) {

        return authenticateUser(email, password) != null;
    }


    // GET USER ID
    public int getUserId(String email, String password) {

        AuthResult result = authenticateUser(email, password);

        if (result != null) {
            return result.userId;
=======
>>>>>>> origin/main
        }

        return -1;
    }

<<<<<<< HEAD

    // GET USER ROLE
    public String getUserRole(String email, String password) {

        AuthResult result = authenticateUser(email, password);

        if (result != null) {
            return result.role;
=======
    // GET USER ROLE
    public String getUserRole(String email, String password) {
        String sql = "SELECT role FROM users " +
                "WHERE email = ? AND password = ? " +
                "AND status <> 'BLOCKED'";

        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getString("role");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
>>>>>>> origin/main
        }

        return null;
    }

<<<<<<< HEAD

=======
>>>>>>> origin/main
    // ADMIN REGISTRATION
    public boolean registerAdmin(
            String name,
            String email,
            String password,
<<<<<<< HEAD
            String verificationCode) {

        final String ADMIN_SECRET_CODE = "829246";
=======
            String verificationCode
    ) {
        // secret verification code
        final String ADMIN_SECRET_CODE ="java_crew";
>>>>>>> origin/main

        if (verificationCode == null ||
                !ADMIN_SECRET_CODE.equals(verificationCode)) {
            return false;
        }

        String sql = "INSERT INTO users (name, email, password, role) " +
                "VALUES (?, ?, ?, 'Admin')";

<<<<<<< HEAD
        String hashedPassword =
                PasswordUtil.hashPassword(password);

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, name);
                statement.setString(2, email);
                statement.setString(3, hashedPassword);

                return statement.executeUpdate() > 0;
            }
=======
        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, password);

            return statement.executeUpdate() > 0;
>>>>>>> origin/main

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

<<<<<<< HEAD

    // FETCH USERS FOR ADMIN SECURITY SCREEN
    public List<Map<String, Object>> getAllUsers() {

=======
    // FETCH USERS FOR THE ADMIN SECURITY SCREEN
    public List<Map<String, Object>> getAllUsers() {
>>>>>>> origin/main
        List<Map<String, Object>> users = new ArrayList<>();

        String sql = "SELECT id, name, email, role, status " +
                "FROM users ORDER BY id";

<<<<<<< HEAD
        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return users;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> user = new HashMap<>();

                    user.put("id", result.getInt("id"));
                    user.put("name", result.getString("name"));
                    user.put("email", result.getString("email"));
                    user.put("role", result.getString("role"));
                    user.put("status", result.getString("status"));

                    users.add(user);
                }
=======
        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()
        ) {
            while (result.next()) {
                Map<String, Object> user = new HashMap<>();

                user.put("id", result.getInt("id"));
                user.put("name", result.getString("name"));
                user.put("email", result.getString("email"));
                user.put("role", result.getString("role"));
                user.put("status", result.getString("status"));

                users.add(user);
>>>>>>> origin/main
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

<<<<<<< HEAD

=======
>>>>>>> origin/main
    // RESTRICT, BLOCK, OR UNBLOCK A NORMAL USER
    public boolean updateUserStatus(int userId, String newStatus) {

        if (newStatus == null ||
                !(newStatus.equals("ACTIVE") ||
                        newStatus.equals("RESTRICTED") ||
                        newStatus.equals("BLOCKED"))) {
<<<<<<< HEAD

            return false;
        }

        String sql = "UPDATE users SET status = ? " +
                "WHERE id = ? AND role = 'User'";

        try (Connection connection = DBConnection.con()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, newStatus);
                statement.setInt(2, userId);

                return statement.executeUpdate() > 0;
            }
=======
            return false;
        }

        // Only normal User accounts can be changed.
        // Admin accounts cannot be blocked using this method.
        String sql = "UPDATE users SET status = ? " +
                "WHERE id = ? AND role = 'User'";

        try (
                Connection connection = DBConnection.con();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, newStatus);
            statement.setInt(2, userId);

            return statement.executeUpdate() > 0;
>>>>>>> origin/main

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
<<<<<<< HEAD


    // INTERNAL AUTHENTICATION RESULT
    private static class AuthResult {

        int userId;
        String role;

        AuthResult(int userId, String role) {
            this.userId = userId;
            this.role = role;
        }
    }
}
=======
}
>>>>>>> origin/main

<<<<<<< HEAD

package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String url =
            "jdbc:mysql://localhost:3306/money_management";

    private static final String username = "root";

    private static final String password = "12345678";
=======
  
        package database;

        import java.sql.Connection;
        import java.sql.DriverManager;
        import java.sql.SQLException;

public class DBConnection {

    static String url =
            "jdbc:mysql://localhost:3306/money_management";

    static String username = "root";

    static String password = "root";
>>>>>>> origin/main

    public static Connection con() {

        try {
<<<<<<< HEAD
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            System.out.println("Database connected successfully!");
=======

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            System.out.println(
                    "Database connected successfully!"
            );
>>>>>>> origin/main

            return connection;

        } catch (Exception e) {

<<<<<<< HEAD
            System.out.println("Database connection failed!");
=======
            System.out.println(
                    "Database connection failed!"
            );

>>>>>>> origin/main
            e.printStackTrace();

            return null;
        }
    }

    public static void main(String[] args) {
<<<<<<< HEAD
        con();
    }
}
=======

        con();

    }
}

>>>>>>> origin/main

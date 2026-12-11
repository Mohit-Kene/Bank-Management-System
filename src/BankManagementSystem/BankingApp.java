package BankManagementSystem;//import java.sql.SQLException;
//import java.sql.DriverManager;
//import java.sql.Connection;
//import java.sql.Statement;
//import java.sql.ResultSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

class BankingApp {

        private static final String url = "jdbc:mysql://localhost:3306/banking_system";

        private static final String username = "root";

        private static final String password = "mohit20066@23";

        public static void main(String[] args)throws SQLException, ClassNotFoundException {
                try {
                    Class.forName("com.mysql.cj.JDBC.Driver");
                }catch (ClassNotFoundException e){
                        e.printStackTrace();
                }

                try {
                        Connection connection = DriverManager.getConnection(url,username,password);
                        Scanner scanner = new Scanner(System.in);
                        User user = new User(connection , scanner);
                        Accounts accounts = new Accounts(connection , scanner);
                        AccountManager accountManager = new AccountManager(connection , scanner);
                }catch (SQLException e){
                        System.out.println(e.getMessage());
                }
        }

}

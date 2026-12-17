package BankManagementSystem;//import java.sql.SQLException;
//import java.sql.DriverManager;
//import java.sql.Connection;
//import java.sql.Statement;
//import java.sql.ResultSet;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

private static Properties loadDatabaseConfig() throws IOException{
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream("db.properties")){
                properties.load(fis);
        }
        return properties;
}

class BankingApp {

        private static final String url = "jdbc:mysql://localhost:3306/banking_system";

        private static final String username = "root";

        private static final String password = "mohit2006@23";

        public static void main(String[] args)throws SQLException, ClassNotFoundException ,IOException{

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                }catch (ClassNotFoundException e){
                        e.printStackTrace();
                }

                try {
                        //application will now read the credentials from db.properties
                        Properties properties = loadDatabaseConfig();

                        String url = properties.getProperty("db.url");
                        String username = properties.getProperty("db.username");
                        String password = properties.getProperty("db.password");

                        Connection connection = DriverManager.getConnection(url,username,password);
                        Scanner scanner = new Scanner(System.in);
                        User user = new User(connection , scanner);
                        Accounts accounts = new Accounts(connection , scanner);
                        AccountManager accountManager = new AccountManager(connection , scanner);

                        String email;
                        Long account_number;
                        while (true){
                                System.out.println("***WELCOME TO OUR BANKING SYSYTEM***");
                                System.out.println();
                                System.out.println("1.Register Account");
                                System.out.println("2.Login Account");
                                System.out.println("3.Exit");
                                System.out.println("Enter your Choise : " );
                                int Choise1 = scanner.nextInt();

                                switch(Choise1){
                                        case 1:
                                                user.register();
                                                break;
                                        case 2:
                                                email = user.login();
                                                if (email!=null) {
                                                        System.out.println();
                                                        System.out.println("User Logged In! ");
                                                        if (!accounts.account_exist(email)) {
                                                                System.out.println();
                                                                System.out.println("1. Open a new Bank Account");
                                                                System.out.println("2. Exit");
                                                                if (scanner.nextInt() == 1) {
                                                                        account_number = accounts.open_account(email);
                                                                        System.out.println("Your Account Number is : " + account_number);
                                                                } else {
                                                                        break;
                                                                }
                                                        }
                                                        account_number = accounts.get_account_number(email);
                                                        int Choise2 = 0;
                                                        while (Choise2 != 5) {
                                                                System.out.println();
                                                                System.out.println("1. Debit Money");
                                                                System.out.println("2. Credit Money");
                                                                System.out.println("3. Transfer Money");
                                                                System.out.println("4. Check Balance");
                                                                System.out.println("5. Log Out");
                                                                System.out.println("Enter your choise : ");
                                                                Choise2 = scanner.nextInt();

                                                                switch (Choise2) {
                                                                        case 1:
                                                                                accountManager.debit_money(account_number);
                                                                                break;
                                                                        case 2:
                                                                                accountManager.creadit_money(account_number);
                                                                                break;
                                                                        case 3:
                                                                                accountManager.transfer_money(account_number);
                                                                                break;
                                                                        case 4:
                                                                                accountManager.getBalance(account_number);
                                                                                break;
                                                                        case 5:
                                                                                break;
                                                                        default:
                                                                                System.out.println("Enter Valid Choise!");
                                                                                break;
                                                                }
                                                        }
                                                }
                                                break;
                                        case 3:
                                                System.out.println("** THANK YOU FOR USING BANKING SYSTEM **");
                                                System.out.println(" EXITING SYSTEM!...");
                                                return;
                                    default:
                                            System.out.println("Inter Valid Choice");
                                            break;
                                }

                        }
                }catch (SQLException e){
                        System.out.println(e.getMessage());
                }
        }

}

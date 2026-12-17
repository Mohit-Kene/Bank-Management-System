package BankManagementSystem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Accounts {
    private Connection connection;

    private Scanner scanner;

    public Accounts(Connection connection ,Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }

    public long open_account(String email){
        String open_account_query = "INSERT INTO accounts (account_number , full_name , email , balance , security_pin)  VALUES (?,?,?,?,?)";

        scanner.nextLine();
        System.out.println("Enter fullname : ");
        String fullname = scanner.nextLine();
        System.out.println("Enter initial amount : ");
        double balance = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter security Pin : ");
        String security_pin = scanner.nextLine();

        try{
            long accountNumber = generate_account_number(email);
            PreparedStatement preparedStatement = connection.prepareStatement(open_account_query);
            preparedStatement.setLong(1,accountNumber);
            preparedStatement.setString(2,fullname);
            preparedStatement.setString(3,email);
            preparedStatement.setDouble(4,balance);
            preparedStatement.setString(5,security_pin);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0){
                return accountNumber;
            }else{
                throw new RuntimeException("Account creation Failed!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        throw new RuntimeException("account already exist");
    }

    public long get_account_number(String email){
        String account_exist_query ="SELECT account_number FROM accounts WHERE email = ?";

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(account_exist_query);
            preparedStatement.setString(1,email);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return resultSet.getLong("account_number");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        throw new RuntimeException("account already exist");
    }

    public long generate_account_number(String email){
        String generate_account_number_query = "SELECT account_number FROM accounts ORDER BY account_number DESC LIMIT 1";

        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(generate_account_number_query);
            if (resultSet.next()){
                long last_accunt_number = resultSet.getLong("account_number");
                return last_accunt_number + 1;
            }else {
                return 1000100;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 10000100;
    }

    public boolean account_exist(String email){
        String account_exist_query ="SELECT * FROM accounts WHERE email = ?";

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(account_exist_query);
            preparedStatement.setString(1,email);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

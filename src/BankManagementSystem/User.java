package BankManagementSystem;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
public class User {
    private Connection connection;

    private Scanner scanner;

    public User(Connection connection ,Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }

    public void register(){
        scanner.nextLine();
        System.out.println("Enter username : ");
        String username = scanner.nextLine();
        System.out.println("Enter email : ");
        String email = scanner.nextLine();
        System.out.println("Enter password : ");
        String password = scanner.nextLine();

        if(user_exist(email)){
            System.out.println("User already exist");
            return;
        }
        String register_query = "INSERT INTO user(full_name , email , password)  VALUES (?,?,?)";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(register_query);
            preparedStatement.setString(1,username);
            preparedStatement.setString(2,email);
            preparedStatement.setString(3,password);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0){
                System.out.println("Registration Succesfull");
            }else{
                System.out.println("Registration Succesfull");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String login(){
        scanner.nextLine();
        System.out.println("Enter email : ");
        String email = scanner.nextLine();
        System.out.println("Enter password : ");
        String password = scanner.nextLine();

        String login_query = "SELECT * FROM user WHERE email= ? AND password = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(login_query);

            preparedStatement.setString(1,email);
            preparedStatement.setString(2,password);
            java.sql.ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return email;
            }else{
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean user_exist(String email){
        String user_exist_query ="SELECT * FROM user WHERE email = ?";

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(user_exist_query);
            preparedStatement.setString(1,email);

            java.sql.ResultSet resultSet = preparedStatement.executeQuery();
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

package BankManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountManager {
    private Connection connection;

    private Scanner scanner;

    public AccountManager(Connection connection ,Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }


    public void creadit_money(long account_number)throws SQLException {
        scanner.nextLine();
        System.out.println("Enter Amount ");
        Double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter Security pin : ");
        String security_Pin = scanner.nextLine();
        if (amount <= 0) {
            System.out.println("Invalid Amount!");
            return;
        }

        try {
            connection.setAutoCommit(false);
            if (account_number!= 0) {
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?");
                preparedStatement.setLong(1, account_number);
                preparedStatement.setString(2, security_Pin);
                ResultSet resultset = preparedStatement.executeQuery();

                if (resultset.next()) {
                    Double current_balance = resultset.getDouble("balance");

                    String creadit_Query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
                    PreparedStatement preparedStatement_c = connection.prepareStatement(creadit_Query);
                    preparedStatement_c.setLong(2, account_number);
                    preparedStatement_c.setDouble(1, amount);
                    int rowaffected = preparedStatement_c.executeUpdate();
                    if (rowaffected > 0) {
                        System.out.println("Amount Credited Succesfully");
                        connection.commit();
                        connection.setAutoCommit(true);
                    } else {
                        System.out.println();
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                } else {
                    System.out.println("Invalid Pin");
                }
            }
        }catch (SQLException e ){
            e.printStackTrace();
        }
        connection.setAutoCommit(true);

    }

    public void debit_money(long account_number)throws SQLException {
        scanner.nextLine();
        System.out.println("Enter Amount ");
        Double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter Security pin : ");
        String security_Pin = scanner.nextLine();
        if (amount <= 0) {
            System.out.println("Invalid Amount!");
            return;
        }
        try {
            connection.setAutoCommit(false);
            if (account_number!= 0) {
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?");
                preparedStatement.setLong(1, account_number);
                preparedStatement.setString(2, security_Pin);
                ResultSet resultset = preparedStatement.executeQuery();

                if (resultset.next()) {
                    Double current_balance = resultset.getDouble("balance");
                    if (amount <= current_balance) {
                        String debit_Query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                        PreparedStatement preparedStatement_d = connection.prepareStatement(debit_Query);
                        preparedStatement_d.setLong(2, account_number);
                        preparedStatement_d.setDouble(1, amount);
                        int rowaffected = preparedStatement_d.executeUpdate();
                        if (rowaffected > 0) {
                            System.out.println("Amount Debited Succesfully");
                            connection.commit();
                            connection.setAutoCommit(true);
                        } else {
                            System.out.println();
                            connection.rollback();
                            connection.setAutoCommit(true);
                        }
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                } else {
                    System.out.println("Invalid Pin");
                }
            }
        }catch (SQLException e ){
            e.printStackTrace();
        }
        connection.setAutoCommit(true);
    }

    public void transfer_money(long sender_account_number)throws SQLException {
        scanner.nextLine();
        System.out.println("Enter Receiver Account number :");
        long receiver_account_number = scanner.nextLong();
        System.out.println("Enter Amount ");
        Double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter Security pin : ");
        String security_Pin = scanner.nextLine();
        if (amount <= 0 || receiver_account_number <= 0) {
            System.out.println("Invalid Amount!");
            return;
        }

        try {
            connection.setAutoCommit(false);
            if (sender_account_number!= 0 && receiver_account_number !=0) {
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?");
                preparedStatement.setLong(1, sender_account_number);
                preparedStatement.setString(2, security_Pin);
                ResultSet resultset = preparedStatement.executeQuery();


                if (resultset.next()) {
                    Double current_balance = resultset.getDouble("balance");
                    if (amount <= current_balance) {
                        String debit_Query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                        String creadit_Query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
                        PreparedStatement debit_preparedStatement = connection.prepareStatement(debit_Query);
                        PreparedStatement creadit_preparedStatement = connection.prepareStatement(creadit_Query);
                        debit_preparedStatement.setDouble(1, amount);
                        debit_preparedStatement.setLong(2, sender_account_number);
                        creadit_preparedStatement.setDouble(1, amount);
                        creadit_preparedStatement.setLong(2, receiver_account_number);
                        int rowaffected_d = debit_preparedStatement.executeUpdate();
                        int rowaffected_c = creadit_preparedStatement.executeUpdate();


                        if (rowaffected_c > 0 && rowaffected_d > 0) {
                            System.out.println("Transection Succesfully");
                            System.out.println("Rs."+amount+" Transfered Succesfully");
                            connection.commit();
                            connection.setAutoCommit(true);
                        } else {
                            System.out.println();
                            connection.rollback();
                            connection.setAutoCommit(true);
                        }
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                } else {
                    System.out.println("Invalid Pin");
                }
            }else {
                System.out.println("Invalid account ");
            }
        }catch (SQLException e ){
            e.printStackTrace();
        }
        connection.setAutoCommit(true);




    }

    public void getBalance(long account_number) {
        scanner.nextLine();
        System.out.println("Enter Security pin : ");
        String security_Pin = scanner.nextLine();

        String getBalance_Query = "SELECT balance FROM accounts WHERE security_pin = ? AND account_number = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(getBalance_Query);
            preparedStatement.setString(1,security_Pin);
            preparedStatement.setLong(2,account_number);
            ResultSet resultset = preparedStatement.executeQuery();
            if (resultset.next()){
                Double balance = resultset.getDouble("balance");
                System.out.println("Balance : "+balance);
            }else {
                System.out.println("Invalide security Pin");
            }
        }catch (SQLException e ){
            e.printStackTrace();
        }

    }

}

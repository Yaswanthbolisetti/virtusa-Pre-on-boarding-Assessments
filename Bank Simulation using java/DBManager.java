import java.sql.*;

class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg){
        super(msg);
    }
}
class InvalidAmountException extends Exception{
    InvalidAmountException(String msg){
        super(msg);
    }
}

class DBManager {
    private static String url = "jdbc:mysql://localhost:3306/bankdb";
    private static String user = "root";
    private static String pwd = "root";
    
    public static Connection getDbConnection() throws SQLException{
        return DriverManager.getConnection(url, user, pwd);
    }

    public static int createAccount(Account acc){
        int rows = 0;
        try{
            Connection conn = DBManager.getDbConnection();
            String query = "insert into Accounts(name,accType,balance) values (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1,acc.getName());
            ps.setString(2, acc.getAccType());
            ps.setDouble(3, acc.getBalance());
            rows = ps.executeUpdate();
            conn.close();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return rows;        
    }

    public static int deposit(int accNo,double amount,String msg) throws InvalidAmountException{
        if(amount < 0){
            throw new InvalidAmountException("Invalid amount");
        }
        int rows = 0;
        try{
            Connection conn = DBManager.getDbConnection();
            String query = "update Accounts set balance = balance + ? where accountNumber = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setDouble(1, amount);
            ps.setInt(2, accNo);
            rows = ps.executeUpdate();


            String query2 = "select balance from Accounts where accountNumber = ?";
            PreparedStatement ps2 = conn.prepareStatement(query2);
            ps2.setInt(1, accNo);
            ResultSet rs = ps2.executeQuery();
            double balance = 0;
            if(rs.next()){
                balance = rs.getDouble("balance");
            }
            if(rows != 0){
                DBManager.makeTransaction(accNo, msg, amount,balance);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return rows;
    }

    public static int withdraw(int accNo,double amount,String msg)throws InsufficientBalanceException,InvalidAmountException{
        int rows = 0;
        if(amount <= 0){
            throw new InvalidAmountException("Invalid Amount");
        }
        try{
            Connection conn = DBManager.getDbConnection();

            String query1 = "select accType,balance from Accounts where accountNumber = ?";
            String query2 = "update Accounts set balance = balance - ? where accountNumber = ?";
            PreparedStatement ps1 = conn.prepareStatement(query1);
            ps1.setInt(1,accNo);
            ResultSet rs1 = ps1.executeQuery();

            double avaBalance = 0;
            String type = "none";

            if(rs1.next()){
                avaBalance = rs1.getDouble("balance");
                type = rs1.getString("accType");
            }
            if(avaBalance < amount){
                throw new InsufficientBalanceException("Insufficient balance");
            }

            PreparedStatement ps2 = conn.prepareStatement(query2);
            ps2.setDouble(1, amount);
            ps2.setInt(2, accNo);
            rows = ps2.executeUpdate();

            if(type.equals("current") && (avaBalance-amount)<1000){
                System.out.println("charges May Apply (low balance)");
            }

            DBManager.makeTransaction(accNo, msg, amount, avaBalance-amount);

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return rows;
    }

    public static void transferMoney(int from,int to,double amount){
        try{
            
            int rows1 = DBManager.withdraw(from, amount, "transfered to " + to);
            if(rows1 == 0){
                System.out.println("trasfer failed during withdrawl");
                return;
            }

            int rows2 = DBManager.deposit(to, amount, "deposited from " + from + " account");
            if(rows2 == 0){
                System.out.println("transfer failed during the deposit");
                DBManager.deposit(from, amount, "refund due to failed transaction");
                return;
            }
            System.out.println("Transaction successful");
        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }catch(InvalidAmountException e){
            System.out.println(e.getMessage());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void makeTransaction(int accNo,String transType,double amount,double balance){
        int rows = 0;
        try{
            Connection conn = DBManager.getDbConnection();
            String query = "insert into transactions(accountNumber,transactiontype,amount,balance) values (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, accNo);
            ps.setString(2, transType);
            ps.setDouble(3, amount);
            ps.setDouble(4, balance);
            rows = ps.executeUpdate();
            if(rows == 0){
                System.out.println("Transaction not noted");
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public static void transactionHistory(int accNo){
        try{
            Connection conn = DBManager.getDbConnection();
            String query = "select * from transactions where accountNumber = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();
            System.out.println("ID\tTYPE\tAMOUNT\tDATE");
            while(rs.next()){
                System.out.println(rs.getInt("transactionId") + "\t" + rs.getString("transactiontype") + "\t" + rs.getDouble("amount") + "\t" + rs.getTimestamp("dateandtime"));
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }    
}

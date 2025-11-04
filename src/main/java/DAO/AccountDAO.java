package DAO;

// SQL
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

// Array and List
import java.util.ArrayList;
import java.util.List;

// Local Files
import Model.Account;
import Util.ConnectionUtil;

public class AccountDAO
{
  public List<Account> getAllAccounts()
  {
    Connection connection = ConnectionUtil.getConnection();
    List<Account> accounts = new ArrayList<>();

    try
    {
      String sql = "SELECT * FROM account";
      PreparedStatement ps = connection.prepareStatement(sql);
      ResultSet rs = ps.executeQuery();

      while(rs.next())
      {
        Account account = new Account
        (
          rs.getInt("account_id"),
          rs.getString("username"),
          rs.getString("password")
        );

        accounts.add(account);                                      
      }
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return accounts;
  }

  //completed
  public Account createAccount(Account account)
  {
    Connection connection = ConnectionUtil.getConnection();

    try
    {
      String sql = "INSERT INTO account (username, password) VALUES (?, ?)";
      PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

      ps.setString(1, account.getUsername());
      ps.setString(2, account.getPassword());

      ps.executeUpdate();

      ResultSet rs = ps.getGeneratedKeys();
      
      if(rs.next())
      {
        account.setAccount_id(rs.getInt(1));
      }

      return account;
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return null;
  }
}

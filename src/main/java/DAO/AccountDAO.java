package DAO;

// SQL
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;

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
        Account account = new Account(rs.getInt("id"),
                                      rs.getString("username"),
                                      rs.getString("password"));
        accounts.add(account);                                      
      }
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return accounts;
  }
}

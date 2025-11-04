package Service;

import java.util.List;

// Local Files
import DAO.AccountDAO;
import Model.Account;

public class AccountService
{
  private AccountDAO accountDAO;

  public AccountService()
  {
    accountDAO = new AccountDAO();
  }

  // Constructor
  public AccountService(AccountDAO accountDAO)
  {
    this.accountDAO = accountDAO;
  }

  //get all the accounts from table
  public List<Account> returnAllAccounts()
  {
    return accountDAO.getAllAccounts();
  }

  // Question 1 - Process new User Registrations
  public Account createAccount(Account account)
  {
    List<Account> make_list = returnAllAccounts();

    if(account.getPassword().length() < 4)
    {
      return null;
    }

    String check_if_blank = account.getUsername();
    if(check_if_blank.isBlank())
    {
      return null;
    }

    //check if username exists
    for(Account a : make_list)
    {
      if(a.getUsername() == account.getUsername())
      {
        return null;
      }
    }

    return accountDAO.createAccount(account);
  }

  // Question 2 - Process User Logins
  //completed
  //completed
  //completed
  public Account userLogin(Account account)
  {
    List<Account> accounts = returnAllAccounts();

    for(Account a : accounts)
    {
      boolean username_match = a.getUsername().equals(account.getUsername());
      boolean password_match = a.getPassword().equals(account.getPassword());

      if(username_match && password_match)
      {
        return a;
      }
    }

    return null;
  }

}

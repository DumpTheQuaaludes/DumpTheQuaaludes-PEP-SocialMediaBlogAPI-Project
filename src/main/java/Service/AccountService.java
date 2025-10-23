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
  public List<Account> getAllAccounts()
  {
    return accountDAO.getAllAccounts();
  }

  public Account createAccount(Account account)
  {
    List<Account> make_list = getAllAccounts();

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
}

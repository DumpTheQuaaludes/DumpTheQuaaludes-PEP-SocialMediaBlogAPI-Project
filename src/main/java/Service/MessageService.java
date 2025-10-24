package Service;

// List
import java.util.List;
import java.util.ArrayList;

// Local Files
import DAO.MessageDAO;
import DAO.AccountDAO;
import Model.Message;
import Model.Account;

public class MessageService
{
  /*  
   *  Message variables
   *  message_id (int)
   *  posted_by (username = string)
   *  message_text (string)
   *  time_posted_epoch (long?)
   */

  private MessageDAO messageDAO;
  private AccountDAO accountDAO;

  public MessageService()
  {
    messageDAO = new MessageDAO();
    accountDAO = new AccountDAO();
  }

  public MessageService(MessageDAO messageDAO, AccountDAO accountDAO)
  {
    this.messageDAO = messageDAO;
    this.accountDAO = accountDAO;
  }

  public boolean verifyMessage(Message message)
  {
    // is message_text blank?
    boolean emptyMessage = message.getMessage_text().isEmpty();

    // is message_text is greater than 255?
    boolean lengthMessage = (message.getMessage_text().length() <= 255);

    // does account exist?
    boolean accountExists = false;
    List<Account> accounts = accountDAO.getAllAccounts();
    for(Account a : accounts)
    {
      if(a.getAccount_id() == message.getPosted_by())
      {
        accountExists = true;
      }
    }
    
    if(emptyMessage && lengthMessage && accountExists)
    {
      return true;
    }

    return false;
  }

  // Question 3 - Process creation of messages
  public Message createMessage(Message message)
  {
    if(verifyMessage(message))
    {
      return null;
    }

    return messageDAO.insertMessage(message);
  }

  // Question 4 - Retrieve all messages
  public List<Message> retrieveMessages()
  {
    return messageDAO.getAllMessages();
  }

  // Question 5 - Retrieve message by ID
  public Message getMessage_id(Message message)
  {
    return messageDAO.getMessageByID(message.getPosted_by());
  }

  // Question 6 - Delete message identified by a message ID
  public boolean deleteMessage(Message message)
  {
    return messageDAO.deleteMessageFromDB(message.getPosted_by());
  }

  // Question 7 - Update a message text identified by message ID
  public Message updateMessage(Message message)
  {
    return messageDAO.updateMessageByID(message);
  }

  // Question 8 - Retrieve all messages written by a particular user
  public List<Message> userHistoryMessage(int user_id)
  {
    return messageDAO.getAllMessagesByUser(user_id);
  }

}

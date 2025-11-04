package Service;

import java.util.ArrayList;
// List
import java.util.List;
//import java.util.ArrayList;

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

  //completed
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

  public boolean verifyAccount(int account_id)
  {
    // does account exist?
    List<Account> accounts = accountDAO.getAllAccounts();
    for(Account a : accounts)
    {
      if(a.getAccount_id() == account_id)
      {
        return true;
      }
    }

    return false;
  }

  public boolean verifyMessage(Message message)
  {
    // is message_text blank?
    if (message.getMessage_text().isEmpty())
    {
      return false;
    }

    // is message_text is greater than 255?
    if (message.getMessage_text().length() > 255)
    {
      return false;
    }

    if(!verifyAccount(message.getPosted_by()))
    {
      return false;
    }

    return true;
  }

  // Question 3 - Process creation of messages
  public Message createMessage(Message message)
  {
    if(!verifyMessage(message))
    {
      return null;
    }

    return messageDAO.insertMessage(message);
  }

  // Question 4 - Retrieve all messages
  public List<Message> retrieveAllMessages()
  {
    return messageDAO.getAllMessages();
  }

  // Question 5 - Retrieve message by ID
  public Message getMessageByID(int message_id)
  {
    return messageDAO.getMessageByID(message_id);
  }

  // Question 6 - Delete message identified by a message ID
  public Message deleteMessage(int message_id)
  {
    return messageDAO.deleteMessageFromDB(message_id);
  }

  // Question 7 - Update a message text identified by message ID
  public Message updateMessage(int message_id, String newText)
  {
      // Validate message text
      if (newText == null || newText.isBlank() || newText.length() > 255)
      {
          return null;
      }

      // Check if message exists
      Message existing = messageDAO.getMessageByID(message_id);
      if (existing == null)
      {
          // No message with this ID
          return null;
      }

      // Apply the update
      existing.setMessage_text(newText);
      return messageDAO.updateMessage(existing);
  }


  // Question 8 - Retrieve all messages written by a particular user
  public List<Message> getAllMessagesByUser(int user_id)
  {
    if(!verifyAccount(user_id))
    {
      return new ArrayList<>();
    }

    List<Message> messages = messageDAO.getAllMessagesByUser(user_id);

    if(messages == null)
    {
      return new ArrayList<>();
    }

    return messages;
  }

}

package Service;

// List
import java.util.List;
import java.util.ArrayList;

// Local Files
import DAO.MessageDAO;
//import DAO.AccountDAO;
import Model.Message;
//import Model.Account;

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

  public MessageService()
  {
    messageDAO = new MessageDAO();
  }

  public MessageService(MessageDAO messageDAO)
  {
    this.messageDAO = messageDAO;
  }

  public Message verifyMessage(Message message)
  {
    return null;
  }

  // Question 3 - Process creation of messages
  public Message createMessage(Message message)
  {
    // does account exist?
    // is message_text blank?
    // is message_text is greater than 255?
    return message;
  }

  // Question 4 - Retrieve all messages
  public List<Message> retrieveMessages()
  {
    return messageDAO.getAllMessages();
  }

  // Question 5 - Retrieve message by ID
  public Message getMessage_id(int user_id)
  {
    return messageDAO.getMessageByID(user_id);
  }

  // Question 6 - Delete message identified by a message ID
  public boolean deleteMessage(int user_id)
  {
    return messageDAO.deleteMessageFromDB(user_id);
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

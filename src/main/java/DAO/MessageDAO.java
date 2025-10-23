package DAO;

// Linked List and Array
import java.util.List;
import java.util.ArrayList;

// SQL 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;

// Local 
import Util.ConnectionUtil;
import Model.Message;

public class MessageDAO
{
  public List<Message> getAllMessages()
  {
    Connection connection = ConnectionUtil.getConnection();
    List<Message> messages = new ArrayList<>();

    try
    {
      // SQL logic
      // Get the name of the table and columns
      String sql = "SELECT * FROM messages";
      PreparedStatement ps = connection.prepareStatement(sql);
      ResultSet rs = ps.executeQuery();

      while(rs.next())
      {
        Message message = new Message(rs.getInt("id"), 
                                      rs.getInt("post_by"),
                                      rs.getString("message"),
                                      rs.getLong("time_posted"));
        messages.add(message);
      }
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return messages;
  }
}

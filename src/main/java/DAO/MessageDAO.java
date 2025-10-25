package DAO;

// Linked List and Array
import java.util.List;

import org.slf4j.impl.StaticMDCBinder;

import java.util.ArrayList;

// SQL 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

// Local 
import Util.ConnectionUtil;
import Model.Message;

public class MessageDAO
{
  //---------------------------------------------------------------------------
  // Question 3
  //---------------------------------------------------------------------------
  public Message insertMessage(Message message)
  {
    Connection connection = ConnectionUtil.getConnection();

    

    try
    {
      String sql = "INSERT INTO message (posted_by, message_text, time_posted_epoch) VALUES (?, ?, ?)";
      PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

      //prepared statement
      ps.setInt(1, message.getPosted_by());
      ps.setString(2, message.getMessage_text());
      ps.setLong(3, message.getTime_posted_epoch());
      
      ps.executeUpdate();

      ResultSet rs = ps.getGeneratedKeys();
      if(rs.next())
      {
        message.setMessage_id(rs.getInt(1));
      }

      return message;
    }
    
    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return null;
  }

  //---------------------------------------------------------------------------
  // Question 4
  //---------------------------------------------------------------------------
  public List<Message> getAllMessages()
  {
    Connection connection = ConnectionUtil.getConnection();
    List<Message> messages = new ArrayList<>();

    try
    {
      // SQL logic
      // Get the name of the table and columns
      String sql = "SELECT * FROM message";
      PreparedStatement ps = connection.prepareStatement(sql);
      ResultSet rs = ps.executeQuery();

      while(rs.next())
      {
        Message message = new Message
        (
          rs.getInt("message_id"), 
          rs.getInt("posted_by"),
          rs.getString("message_text"),
          rs.getLong("time_posted_epoch")
        );

        messages.add(message);
      }
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return messages;
  }

  //---------------------------------------------------------------------------
  // Question 5
  //---------------------------------------------------------------------------
  public Message getMessageByID(int find_message_id)
  {
    Connection connection = ConnectionUtil.getConnection();

    try
    {
      String sql = "SELECT * FROM message WHERE message_id = ?";
      PreparedStatement ps = connection.prepareStatement(sql);

      ps.setInt(1, find_message_id);

      ResultSet rs = ps.executeQuery();

      if(rs.next())
      {
        return new Message
        (
          rs.getInt("message_id"),
          rs.getInt("posted_by"),
          rs.getString("message_text"),
          rs.getLong("time_posted_epoch")
        );
      }
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return null;
  }
  
  //---------------------------------------------------------------------------
  // Question 6
  //---------------------------------------------------------------------------
  public Message deleteMessageFromDB(int message_id)
  {
    Connection connection = ConnectionUtil.getConnection();
    
    try
    {
      Message deleted_message = getMessageByID(message_id);

      String sql = "DELETE FROM message WHERE message_id = ?";
      PreparedStatement ps = connection.prepareStatement(sql);

      ps.setInt(1, message_id);

      ps.executeQuery();

      return deleted_message;
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return null;
  }
  
  //---------------------------------------------------------------------------
  // Question 7
  //---------------------------------------------------------------------------
  public Message updateMessageByID(Message update_message)
  {
    Connection connection = ConnectionUtil.getConnection();

    try
    {
      String sql = "SELECT * FROM message WHERE message_id = ?";
      PreparedStatement ps = connection.prepareStatement(sql);
      ps.setInt(1, update_message.getMessage_id());

      ResultSet rs = ps.executeQuery();

      if(rs.next())
      {
        update_message.setPosted_by(rs.getInt("posted_by"));
        update_message.setMessage_text(rs.getString("message_text"));
        update_message.setTime_posted_epoch(rs.getLong("time_posted_epoch"));
      }

      return update_message;
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    } 

    return null;
  }

  //---------------------------------------------------------------------------
  // Question 8
  //---------------------------------------------------------------------------
  public List<Message> getAllMessagesByUser(int user_id)
  {
    Connection connection = ConnectionUtil.getConnection();
    List<Message> messages = new ArrayList<>();

    try
    {
      String sql = "SELECT * FROM message WHERE posted_by = ?";
      PreparedStatement ps = connection.prepareStatement(sql);

      ps.setInt(1, user_id);

      ResultSet rs = ps.executeQuery();

      while(rs.next())
      {
        Message message = new Message
        (
          rs.getInt("message_id"),
          user_id,
          rs.getString("message_text"),
          rs.getLong("time_posted_epoch")
        );

        messages.add(message);
      }

      return messages;
    }

    catch(SQLException e)
    {
      System.out.println(e.getMessage());
    }

    return null;
  }
}
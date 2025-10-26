package Controller;

import Service.AccountService;
import io.javalin.Javalin;
import io.javalin.http.Context;

import Service.AccountService;
import Service.MessageService;

import static org.mockito.ArgumentMatchers.nullable;

import Model.Account;
import Model.Message;

import java.util.List;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller. The endpoints you will need can be
 * found in readme.md as well as the test cases. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
public class SocialMediaController {
    /**
     * In order for the test cases to work, you will need to write the endpoints in the startAPI() method, as the test
     * suite must receive a Javalin object from this method.
     * @return a Javalin app object which defines the behavior of the Javalin controller.
     */

    private AccountService accountService;
    private MessageService messageService;

    public SocialMediaController()
    {
        accountService = new AccountService();
        messageService = new MessageService();
    }

    public Javalin startAPI() {
        Javalin app = Javalin.create();
        //app.get("example-endpoint", this::exampleHandler);

        //Question 1: Register User
        app.post("/register", this::registerUser);

        // Question 2: Login user
        app.post("/login", this::loginUser);

        // Question 3: Create new message
        app.post("/messages", this::createMessage);

        // Question 4: Retrieve all messages
        app.get("/messages", this::getAllMessages);
         
        // Question 5: Retrieve message by ID
        app.get("/messages/{message_id}", this::getMessageByID);

        // Question 6: Delete message by ID
        app.delete("/messages/{message_id}", this::deleteMessageByID);

        // Question 7: Update Message by ID
        app.patch("/messages/{message_id}", this::updateMessageByID);

        // Question 8: Retrieve all messages by user
        app.get("/accounts/{account_id}/messages", this::getMessagesByUser);

        return app;
    }

    public <T> void jsonResponse(Context ctx, T object, int success, int failure)
    {
        if(object != null)
        {
            ctx.json(object).status(success);
        }

        else
        {
            ctx.status(failure);
        }
    }

    //---------------------------------------------------------------------------
    // Question 1
    //---------------------------------------------------------------------------
    private void registerUser(Context ctx)
    {
        Account account = ctx.bodyAsClass(Account.class);
        Account created_account = accountService.createAccount(account);

        jsonResponse(ctx, created_account, 200, 400);
    }

    //---------------------------------------------------------------------------
    // Question 2
    //---------------------------------------------------------------------------
    private void loginUser(Context ctx)
    {
        Account account = ctx.bodyAsClass(Account.class);
        Account account_login = accountService.userLogin(account);

        jsonResponse(ctx, account_login, 200, 401);
    }

    //---------------------------------------------------------------------------
    // Question 3
    //---------------------------------------------------------------------------
    private void createMessage(Context ctx)
    {
        Message message = ctx.bodyAsClass(Message.class);
        Message create_message = messageService.createMessage(message);


        jsonResponse(ctx, create_message, 200, 400);
    }

    //---------------------------------------------------------------------------
    // Question 4
    //---------------------------------------------------------------------------
    // 
    private void getAllMessages(Context ctx)
    {
        List<Message> message_list = messageService.retrieveAllMessages();

        jsonResponse(ctx, message_list, 200, 200);
        
    }

    //---------------------------------------------------------------------------
    // Question 5
    //---------------------------------------------------------------------------
    private void getMessageByID(Context ctx)
    {
        int message_id = Integer.parseInt(ctx.pathParam("message_id"));
        Message message_by_id = messageService.getMessageByID(message_id);

        jsonResponse(ctx, message_by_id, 200, 200);

    }

    //---------------------------------------------------------------------------
    // Question 6
    //---------------------------------------------------------------------------
    private void deleteMessageByID(Context ctx)
    {
        int message_id = Integer.parseInt(ctx.pathParam("message_id"));

        Message messege_delete = messageService.deleteMessage(message_id);

        jsonResponse(ctx, messege_delete, 200, 200);

    }

//---------------------------------------------------------------------------
// Question 7 - Update message text by ID
//---------------------------------------------------------------------------
private void updateMessageByID(Context ctx)
{
    int message_id = Integer.parseInt(ctx.pathParam("message_id"));
    Message messageData = ctx.bodyAsClass(Message.class);

    Message updatedMessage = messageService.updateMessage(message_id, messageData.getMessage_text());

    if (updatedMessage != null)
    {
        ctx.json(updatedMessage).status(200);
    }
    else
    {
        ctx.status(400);
    }
}

    //---------------------------------------------------------------------------
    // Question 8
    //---------------------------------------------------------------------------
    private void getMessagesByUser(Context ctx)
    {
        int account_id = Integer.parseInt(ctx.pathParam("account_id"));
        List<Message> message_history = messageService.getAllMessagesByUser(account_id);

        ctx.json(message_history).status(200);
    }
}
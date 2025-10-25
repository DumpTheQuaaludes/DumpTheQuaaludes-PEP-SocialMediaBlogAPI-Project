package Controller;

import Service.AccountService;
import io.javalin.Javalin;
import io.javalin.http.Context;

import Service.AccountService;
import Service.MessageService;

import static org.mockito.ArgumentMatchers.nullable;

import Model.Account;
import Model.Message;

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
        app.post("/accounts/{account_id}/messages", this::getMessagesByUser);

        return app;
    }

    /**
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
     */
    private void exampleHandler(Context context)
    {
        context.json("sample text");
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
        Account account_login = accountService.createAccount(account);

        if(account_login != null)
        {
            ctx.json(account_login).status(200);
        }

        else
        {
            ctx.status(401);
        }
    }

    //---------------------------------------------------------------------------
    // Question 3
    //---------------------------------------------------------------------------
    private void createMessage(Context ctx)
    {
        Message message = ctx.bodyAsClass(Message.class);
        Message create_message = messageService.createMessage(message);

        if(create_message != null)
        {
            ctx.json(create_message).status(200);
        }

        else
        {
            ctx.status(400);
        }
    }

    //---------------------------------------------------------------------------
    // Question 4
    //---------------------------------------------------------------------------
    private void getAllMessages(Context ctx)
    {

    }

    //---------------------------------------------------------------------------
    // Question 5
    //---------------------------------------------------------------------------
    private void getMessageByID(Context ctx)
    {

    }

    //---------------------------------------------------------------------------
    // Question 6
    //---------------------------------------------------------------------------
    private void deleteMessageByID(Context ctx)
    {

    }

    //---------------------------------------------------------------------------
    // Question 7
    //---------------------------------------------------------------------------
    private void updateMessageByID(Context ctx)
    {

    }

    //---------------------------------------------------------------------------
    // Question 8
    //---------------------------------------------------------------------------
    private void getMessagesByUser(Context ctx)
    {

    }
}
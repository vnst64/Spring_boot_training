
public class EmailMessage implements SendMess{
    @Override
    public void sendMessage(String message){

        System.out.println("Send email: " + message);

    }
}

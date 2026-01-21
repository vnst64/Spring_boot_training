package org.example.demo2;

public class Client {
    //nếu muốn thay đổi cách gửi mail thì phải tạo đối tượng mới => liên kết chặt
   // private EmailMessage emailMessage = new EmailMessage();

    // => Sử dụng Dependency Injection để giảm bớt phụ thuộc vào class => tạo 1 interface sendmess

    private SendMess guimess;
    // vì SendMess chỉ là interface nên khi gọi đến method gửi sẽ k bt gọi đến tk nào
    // => tạo constructor để truyền cách gửi mess vào


    //contructor-based
//    public Client(SendMess sendMessage){
//        this.guimess = sendMessage;
//    }

    //setter-based
    public void setGuimess(SendMess sendMessage){

        this.guimess = sendMessage;
    }

    //method gui mail
    public void sendMessage(String message){

        guimess.sendMessage(message);
    }
}

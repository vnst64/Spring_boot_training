//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        SendMess email = new EmailMessage();
//        SendMess sms = new SMSMessage();
//
////        Client client = new Client(sms);
//        Client client = new Client();
//        client.setGuimess(sms);
//
//        client.sendMessage("Hello World");

        Car carTQ =  new CarTQ();
        Car carJP =  new CarJP();

        Driver driver = new Driver();
       driver.setCar(carJP);
       driver.khoiDong("no may");


    }
}
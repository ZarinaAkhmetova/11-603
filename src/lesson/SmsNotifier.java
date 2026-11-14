package lesson;

public class SmsNotifier extends Notifier{
    @Override
    void send(String to, String message){
        //...
        System.out.println("sms" + message + "was sent to" + to);

    }

}

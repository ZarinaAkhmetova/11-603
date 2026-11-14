package lesson;

public class LoggingEmailNotifier extends EmailNotifier{

    @Override
    void send(String to, String message){
        super.send(to, message);
        System.out.println("email" + message + "was sent to" + to);
    }
}

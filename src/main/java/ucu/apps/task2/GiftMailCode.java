package ucu.apps.task2;

public class GiftMailCode implements MailCode {
    @Override
    public String generate(Client client) {
        return "Dear " + client.getName() + ", you have received a special gift!";
    }
}

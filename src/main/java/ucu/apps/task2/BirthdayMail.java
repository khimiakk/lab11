package ucu.apps.task2;

public class BirthdayMail implements MailCode {
    @Override
    public String generate(Client client) {
        return "Happy Birthday, " + client.getName() + "!";
    }
}

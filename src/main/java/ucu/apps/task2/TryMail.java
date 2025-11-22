package ucu.apps.task2;

public class TryMail {
    public static void main(String[] args) {
        Client client = Client.builder()
                .age(18)
                .email("example@gmail.com")
                .name("Victoria")
                .sex("female")
                .build();

        MailCode birthdayCode = new BirthdayMail();
        MailCode giftCode = new GiftMailCode();

        MailBox mailBox = new MailBox();
        mailBox.addMailInfo(new MailInfo(client, birthdayCode));
        mailBox.addMailInfo(new MailInfo(client, giftCode));

        mailBox.sendAll();
    }
}

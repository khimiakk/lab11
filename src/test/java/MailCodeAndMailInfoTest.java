import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import ucu.apps.task2.*;

class MailCodeAndMailInfoTest {

    @Test
    void birthdayMailGeneratesCorrectText() {
        Client client = Client.builder()
                .name("Victoria")
                .age(18)
                .sex("female")
                .email("example@gmail.com")
                .build();

        MailCode code = new BirthdayMail();
        String text = code.generate(client);

        assertEquals("Happy Birthday, Victoria!", text);
    }

    @Test
    void giftMailCodeGeneratesCorrectText() {
        Client client = Client.builder()
                .name("Victoria")
                .age(18)
                .sex("female")
                .email("example@gmail.com")
                .build();

        MailCode code = new GiftMailCode();
        String text = code.generate(client);

        assertEquals("Dear Victoria, you have received a special gift!", text);
    }

    @Test
    void mailInfoDelegatesToMailCodeStrategy() {
        Client client = Client.builder()
                .name("Victoria")
                .age(18)
                .sex("female")
                .email("example@gmail.com")
                .build();

        MailCode code = new BirthdayMail();
        MailInfo info = new MailInfo(client, code);

        String generated = info.generate();

        assertEquals("Happy Birthday, Victoria!", generated);
    }
}


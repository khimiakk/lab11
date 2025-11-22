package ucu.apps.task2;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MailInfo {
    private Client client;
    private MailCode code;

    public String generate() {
        return code.generate(client);
    }
}

package ucu.apps.task1;

import lombok.Builder;
import lombok.Singular;
import lombok.ToString;

import java.util.List;

enum Gender {
    MALE, FEMALE
}

@Builder
@ToString
public class User {
    private String name;
    private int age;
    private Gender gender;
    private double weight;
    private double height;

    @Singular
    private List<String> hobbies;

    public static void main(String[] args) {
        User user = User.builder()
                .name("Victoria")
                .age(17)
                .gender(Gender.FEMALE)
                .hobby("Traveling")
                .hobby("Hiking")
                .build();
        System.out.println(user);
    }
}
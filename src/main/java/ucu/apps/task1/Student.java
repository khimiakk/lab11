package ucu.apps.task1;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Singular;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class Student extends Human {

    @Singular
    private List<String> courses;

    public static void main(String[] args) {
        Human human = Student.builder()
                .firstName("Victoria")
                .lastName("Khimiak")
                .age(17)
                .email("example@gmail.com")
                .gender("female")
                .course("Math")
                .course("Physics")
                .build();

        System.out.println(human);
    }
}

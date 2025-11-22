import org.junit.jupiter.api.Test;

import ucu.apps.task1.Student;
import ucu.apps.task1.User;

import static org.junit.jupiter.api.Assertions.*;

class UserAndStudentTest {

    @Test
    void userBuilderBuildsAndToStringContainsNameAndHobbies() {
        User user = User.builder()
                .name("Victoria")
                .age(17)
                .hobby("Traveling")
                .hobby("Hiking")
                .build();

        String text = user.toString();

        assertNotNull(text);
        assertTrue(text.contains("Victoria"), "toString() should contain name");
        assertTrue(text.contains("Traveling"), "toString() should contain first hobby");
        assertTrue(text.contains("Hiking"), "toString() should contain second hobby");
    }

    @Test
    void studentSuperBuilderSetsInheritedFieldsAndCourses() {
        Student student = Student.builder()
                .firstName("Victoria")
                .lastName("Khimiak")
                .age(17)
                .email("example@gmail.com")
                .gender("female")
                .course("Math")
                .course("Physics")
                .build();

        assertEquals("Victoria", student.getFirstName());
        assertEquals("Khimiak", student.getLastName());
        assertEquals(17, student.getAge());
        assertEquals("example@gmail.com", student.getEmail());
        assertEquals("female", student.getGender());

        assertNotNull(student.getCourses());
        assertEquals(2, student.getCourses().size());
        assertTrue(student.getCourses().contains("Math"));
        assertTrue(student.getCourses().contains("Physics"));
    }
}


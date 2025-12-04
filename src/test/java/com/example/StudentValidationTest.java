package com.example;

import com.example.model.Student;
import com.example.validation.InvalidDataException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentValidationTest {

    @Test
    void testCreateValidStudent() {
        assertDoesNotThrow(() -> {
            new Student(
                    "Дмитро",
                    "Ревега",
                    "ЧНУ",
                    "Матфак",
                    "+380950197503",
                    "311 Б",
                    20
            );
        });
    }

    @Test
    void testCreateInvalidStudentCollectsAllErrors() {
        InvalidDataException ex = assertThrows(InvalidDataException.class, () -> {
            new Student(
                    "",       // firstName invalid
                    "",       // lastName invalid
                    "",       // university invalid
                    " ",      // faculty invalid
                    "123",    // phone invalid
                    "",       // group invalid
                    0         // age invalid
            );
        });

        List<String> errors = ex.getErrors();
        assertTrue(errors.size() >= 3, "Expected several validation errors");
        assertTrue(errors.stream().anyMatch(e -> e.contains("firstName")));
        assertTrue(errors.stream().anyMatch(e -> e.contains("age")));
        assertTrue(errors.stream().anyMatch(e -> e.contains("phone")));
    }

    @Test
    void testSetterValidationKeepsOldValue() throws InvalidDataException {
        Student s = new Student(
                "Тарас",
                "Шевченко",
                "ЧНУ",
                "Матфак",
                "+380501234567",
                "313 В",
                21
        );

        int oldAge = s.getAge();
        assertThrows(InvalidDataException.class, () -> s.setAge(0));
        assertEquals(oldAge, s.getAge(), "Age should remain unchanged after failed validation");
    }
}

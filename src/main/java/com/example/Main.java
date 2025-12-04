package com.example;

import com.example.model.Student;
import com.example.repository.StudentRepository;
import com.example.validation.InvalidDataException;

import java.util.List;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        configureLogging();

        StudentRepository repository = new StudentRepository();

        // Valid student
        try {
            Student validStudent = new Student(
                    "Дмитро",
                    "Ревега",
                    "ЧНУ",
                    "Матфак",
                    "+380950197503",
                    "311 Б",
                    20
            );
            repository.add(validStudent);
        } catch (InvalidDataException e) {
            logger.log(Level.SEVERE, "Unexpected validation error for valid student: " + e.getMessage(), e);
        }

        // Invalid student example
        try {
            Student invalidStudent = new Student(
                    "",        // invalid firstName
                    "",        // invalid lastName
                    "",        // invalid university
                    " ",       // invalid faculty
                    "12345",   // too short phone
                    "",        // invalid group
                    0          // invalid age
            );
            repository.add(invalidStudent);
        } catch (InvalidDataException e) {
            logger.warning("Validation failed when creating invalid student: " + e.getMessage());
            System.out.println("Caught InvalidDataException with errors:");
            for (String err : e.getErrors()) {
                System.out.println(" - " + err);
            }
        }

        // Demonstrate setter validation
        try {
            Student student = new Student(
                    "Іван",
                    "Іванов",
                    "ЧНУ",
                    "Матфак",
                    "+380501112233",
                    "312 А",
                    19
            );
            repository.add(student);

            logger.info("Trying to set invalid age for student using setter...");
            try {
                student.setAge(0); // should fail
            } catch (InvalidDataException e) {
                logger.warning("Setter validation failed: " + e.getMessage());
                System.out.println("Setter validation errors: " + e.getErrors());
            }
        } catch (InvalidDataException e) {
            logger.log(Level.SEVERE, "Unexpected validation error", e);
        }

        System.out.println("Final students in repository:");
        List<Student> all = repository.getAll();
        for (Student s : all) {
            System.out.println(" * " + s);
        }
    }

    private static void configureLogging() {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);
        for (var h : root.getHandlers()) {
            if (h instanceof ConsoleHandler) {
                h.setLevel(Level.INFO);
            }
        }
    }
}

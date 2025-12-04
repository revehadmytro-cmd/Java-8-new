package com.example.repository;

import com.example.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class StudentRepository {

    private static final Logger logger = Logger.getLogger(StudentRepository.class.getName());

    private final List<Student> students = new ArrayList<>();

    public void add(Student student) {
        logger.info("Attempting to add student: " + student);
        if (student == null) {
            logger.warning("Cannot add null student");
            throw new IllegalArgumentException("student cannot be null");
        }
        students.add(student);
        logger.info("Successfully added student: " + student);
    }

    public void update(int index, Student newStudent) {
        logger.info("Attempting to update student at index " + index + " with: " + newStudent);
        if (newStudent == null) {
            logger.warning("Cannot update with null student");
            throw new IllegalArgumentException("newStudent cannot be null");
        }
        if (index < 0 || index >= students.size()) {
            logger.warning("Index out of bounds: " + index);
            throw new IndexOutOfBoundsException("No student at index " + index);
        }
        students.set(index, newStudent);
        logger.info("Successfully updated student at index " + index);
    }

    public List<Student> getAll() {
        return new ArrayList<>(students);
    }

    public int size() {
        return students.size();
    }
}

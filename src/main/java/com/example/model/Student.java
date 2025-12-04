package com.example.model;

import com.example.validation.InvalidDataException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student {

    private String firstName;
    private String lastName;
    private String university;
    private String faculty;
    private String phone;
    private String group;
    private int age;

    public Student(String firstName,
                   String lastName,
                   String university,
                   String faculty,
                   String phone,
                   String group,
                   int age) throws InvalidDataException {
        validateAll(firstName, lastName, university, faculty, phone, group, age);
        this.firstName = firstName;
        this.lastName = lastName;
        this.university = university;
        this.faculty = faculty;
        this.phone = phone;
        this.group = group;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) throws InvalidDataException {
        validateAll(firstName, this.lastName, this.university, this.faculty, this.phone, this.group, this.age);
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) throws InvalidDataException {
        validateAll(this.firstName, lastName, this.university, this.faculty, this.phone, this.group, this.age);
        this.lastName = lastName;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) throws InvalidDataException {
        validateAll(this.firstName, this.lastName, university, this.faculty, this.phone, this.group, this.age);
        this.university = university;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) throws InvalidDataException {
        validateAll(this.firstName, this.lastName, this.university, faculty, this.phone, this.group, this.age);
        this.faculty = faculty;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) throws InvalidDataException {
        validateAll(this.firstName, this.lastName, this.university, this.faculty, phone, this.group, this.age);
        this.phone = phone;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) throws InvalidDataException {
        validateAll(this.firstName, this.lastName, this.university, this.faculty, this.phone, group, this.age);
        this.group = group;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidDataException {
        validateAll(this.firstName, this.lastName, this.university, this.faculty, this.phone, this.group, age);
        this.age = age;
    }

    private void validateAll(String firstName,
                             String lastName,
                             String university,
                             String faculty,
                             String phone,
                             String group,
                             int age) throws InvalidDataException {
        List<String> errors = new ArrayList<>();

        if (firstName == null || firstName.isBlank()) {
            errors.add("firstName: cannot be empty");
        }
        if (lastName == null || lastName.isBlank()) {
            errors.add("lastName: cannot be empty");
        }
        if (university == null || university.isBlank()) {
            errors.add("university: cannot be empty");
        }
        if (faculty == null || faculty.isBlank()) {
            errors.add("faculty: cannot be empty");
        }
        if (group == null || group.isBlank()) {
            errors.add("group: cannot be empty");
        }
        if (phone == null || phone.isBlank()) {
            errors.add("phone: cannot be empty");
        } else {
            String digits = phone.replaceAll("\\D+", "");
            if (digits.length() < 10) {
                errors.add("phone: must contain at least 10 digits");
            }
        }
        if (age <= 0) {
            errors.add("age: must be > 0");
        } else if (age > 120) {
            errors.add("age: must be <= 120");
        }

        if (!errors.isEmpty()) {
            throw new InvalidDataException(errors);
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", university='" + university + '\'' +
                ", faculty='" + faculty + '\'' +
                ", phone='" + phone + '\'' +
                ", group='" + group + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return age == student.age &&
                Objects.equals(firstName, student.firstName) &&
                Objects.equals(lastName, student.lastName) &&
                Objects.equals(university, student.university) &&
                Objects.equals(faculty, student.faculty) &&
                Objects.equals(phone, student.phone) &&
                Objects.equals(group, student.group);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, university, faculty, phone, group, age);
    }
}

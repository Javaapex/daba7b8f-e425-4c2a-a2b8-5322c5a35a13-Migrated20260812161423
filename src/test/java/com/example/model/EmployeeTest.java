package com.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeTest {

    @Mock
    private Employee employee;

    @InjectMocks
    private Employee underTest;

    @BeforeEach
    void setup() {
        underTest = new Employee(1, "John Doe", "Developer", "IT", "john.doe@example.com");
    }

    @Test
    void testConstructor() {
        // Test with valid input
        Employee employee = new Employee(1, "John Doe", "Developer", "IT", "john.doe@example.com");
        assertThat(employee.getId()).isEqualTo(1);
        assertThat(employee.getName()).isEqualTo("John Doe");
        assertThat(employee.getRole()).isEqualTo("Developer");
        assertThat(employee.getDepartment()).isEqualTo("IT");
        assertThat(employee.getEmail()).isEqualTo("john.doe@example.com");

        // Test with null input
        assertThrows(NullPointerException.class, () -> new Employee(null, "John Doe", "Developer", "IT", "john.doe@example.com"));
    }

    @Test
    void testGetId() {
        // Test with valid input
        int id = underTest.getId();
        assertThat(id).isEqualTo(1);

        // Test with null input
        assertThrows(NullPointerException.class, () -> new Employee(1, null, "Developer", "IT", "john.doe@example.com").getId());
    }

    @Test
    void testGetName() {
        // Test with valid input
        String name = underTest.getName();
        assertThat(name).isEqualTo("John Doe");

        // Test with null input
        assertThrows(NullPointerException.class, () -> new Employee(1, null, "Developer", "IT", "john.doe@example.com").getName());
    }

    @Test
    void testGetRole() {
        // Test with valid input
        String role = underTest.getRole();
        assertThat(role).isEqualTo("Developer");

        // Test with null input
        assertThrows(NullPointerException.class, () -> new Employee(1, "John Doe", null, "IT", "john.doe@example.com").getRole());
    }

    @Test
    void testGetDepartment() {
        // Test with valid input
        String department = underTest.getDepartment();
        assertThat(department).isEqualTo("IT");

        // Test with null input
        assertThrows(NullPointerException.class, () -> new Employee(1, "John Doe", "Developer", null, "john.doe@example.com").getDepartment());
    }

    @Test
    void testGetEmail() {
        // Test with valid input
        String email = underTest.getEmail();
        assertThat(email).isEqualTo("john.doe@example.com");

        // Test with null input
        assertThrows(NullPointerException.class, () -> new Employee(1, "John Doe", "Developer", "IT", null).getEmail());
    }
}
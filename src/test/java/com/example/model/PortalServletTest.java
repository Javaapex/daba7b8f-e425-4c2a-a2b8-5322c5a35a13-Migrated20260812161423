package com.example.model;

import com.example.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class PortalServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private PortalServlet servlet;

    @BeforeEach
    public void setup() {
        servlet.init();
    }

    @Test
    public void testDoGet_EmployeesPage() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("employees");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/employees.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_EmployeePage() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("employee");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/employee-details.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_DepartmentsPage() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("departments");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/departments.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_ProjectsPage() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("projects");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/projects.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_ReportsPage() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("reports");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/reports.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_HomePage() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn(null);

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_EmptyPageParameter() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_NullPageParameter() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn(null);

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).setAttribute("employees", servlet.employees);
        verify(request).setAttribute("employeeCount", servlet.employees.size());
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    public void testDoGet_PageParameterNotFound() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("page")).thenReturn("unknown");

        // Act and Assert
        assertThrows(ServletException.class, () -> servlet.doGet(request, response));
    }
}
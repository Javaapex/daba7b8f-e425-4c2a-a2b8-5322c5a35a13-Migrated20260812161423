package com.example.model;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: PortalServlet.java
 * Package: com.example.model
 */


import com.example.model.Employee;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/portal")
public class PortalServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private List<Employee> employees;

    @Override
    public void init() {
        employees = Arrays.asList(
            new Employee(101, "Anitha", "Java Developer", "Engineering", "anitha@example.com"),
            new Employee(102, "Rahul", "QA Engineer", "Quality", "rahul@example.com"),
            new Employee(103, "Meena", "Business Analyst", "Business", "meena@example.com")
        );
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("employees", employees);
        request.setAttribute("employeeCount", employees.size());

        String page = request.getParameter("page");
        if (page == null || page.isBlank()) page = "home";

        String target;
        switch (page) {
            case "employees": target = "/employees.jsp"; break;
            case "employee": target = "/employee-details.jsp"; break;
            case "departments": target = "/departments.jsp"; break;
            case "projects": target = "/projects.jsp"; break;
            case "reports": target = "/reports.jsp"; break;
            default: target = "/home.jsp";
        }
        request.getRequestDispatcher(target).forward(request, response);
    }
}

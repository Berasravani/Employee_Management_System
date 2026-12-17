
package com.ems.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.model.User;
import com.ems.service.EmployeeService;
import com.ems.service.impl.EmployeeServiceImpl;

@WebServlet("/admin/add-employee")
public class AddEmployeeServlet extends HttpServlet {

    private EmployeeService employeeService;

    @Override
    public void init() throws ServletException {
        employeeService = new EmployeeServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/views/add-employee.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            String name = request.getParameter("employeeName");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String department = request.getParameter("department");
            String designation = request.getParameter("designation");
            double salary = Double.parseDouble(
                request.getParameter("salary")
            );
            String contact = request.getParameter("contact");
            String address = request.getParameter("address");
            String dateValue = request.getParameter("joiningDate");

            Date joiningDate = null;

            if (dateValue != null && !dateValue.trim().isEmpty()) {
                joiningDate = Date.valueOf(dateValue);
            }

            // Create User object
            User user = new User();

            user.setEmail(email);
            user.setPassword(password);
            user.setRole("EMPLOYEE");

            // Create Employee object
            Employee employee = new Employee();

            employee.setEmployeeName(name);
            employee.setEmail(email);
            employee.setDepartment(department);
            employee.setDesignation(designation);
            employee.setSalary(salary);
            employee.setContact(contact);
            employee.setAddress(address);
            employee.setJoiningDate(joiningDate);

            // Save both user and employee records
            boolean result =
                employeeService.registerEmployee(user, employee);

            if (result) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/admin/dashboard?success=added"
                );

                return;
            }

            request.setAttribute(
                "error",
                "Unable to add employee. Email may already exist."
            );

        } catch (IllegalArgumentException e) {

            request.setAttribute(
                "error",
                "Please enter a valid salary and joining date."
            );
        }

        request.getRequestDispatcher(
            "/WEB-INF/views/add-employee.jsp"
        ).forward(request, response);
    }
}

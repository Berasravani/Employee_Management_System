
package com.ems.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.User;
import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.impl.EmployeeServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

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
            "/WEB-INF/views/register.jsp"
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
            Date joiningDate = Date.valueOf(
                request.getParameter("joiningDate")
            );

            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            user.setRole("EMPLOYEE");

            Employee employee = new Employee();
            employee.setEmployeeName(name);
            employee.setEmail(email);
            employee.setDepartment(department);
            employee.setDesignation(designation);
            employee.setSalary(salary);
            employee.setContact(contact);
            employee.setAddress(address);
            employee.setJoiningDate(joiningDate);

            boolean registered =
                employeeService.registerEmployee(user, employee);

            if (registered) {
                request.setAttribute(
                    "success",
                    "Registration successful! Please login."
                );
            } else {
                request.setAttribute(
                    "error",
                    "Registration failed. Email may already exist."
                );
            }

        } catch (IllegalArgumentException e) {
            request.setAttribute(
                "error",
                "Please enter valid salary and joining date."
            );
        } catch (Exception e) {
            request.setAttribute(
                "error",
                "Something went wrong. Please try again."
            );
        }

        request.getRequestDispatcher(
            "/WEB-INF/views/register.jsp"
        ).forward(request, response);
    }
}


package com.ems.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.impl.EmployeeServiceImpl;

@WebServlet("/admin/edit-employee")
public class EditEmployeeServlet extends HttpServlet {

    private EmployeeService employeeService;

    @Override
    public void init() throws ServletException {
        employeeService = new EmployeeServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int employeeId = Integer.parseInt(
                request.getParameter("id")
            );

            Employee employee =
                employeeService.getEmployeeById(employeeId);

            if (employee == null) {
                response.sendRedirect(
                    request.getContextPath() + "/admin/dashboard"
                );
                return;
            }

            request.setAttribute("employee", employee);

            request.getRequestDispatcher(
                "/WEB-INF/views/edit-employee.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendRedirect(
                request.getContextPath() + "/admin/dashboard"
            );
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            int employeeId = Integer.parseInt(
                request.getParameter("employeeId")
            );

            String name = request.getParameter("employeeName");
            String email = request.getParameter("email");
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

            // Retrieve existing employee
            Employee employee =
                employeeService.getEmployeeById(employeeId);

            if (employee == null) {
                response.sendRedirect(
                    request.getContextPath() + "/admin/dashboard"
                );
                return;
            }

            // Update employee details
            employee.setEmployeeName(name);
            employee.setEmail(email);
            employee.setDepartment(department);
            employee.setDesignation(designation);
            employee.setSalary(salary);
            employee.setContact(contact);
            employee.setAddress(address);
            employee.setJoiningDate(joiningDate);

            boolean updated =
                employeeService.updateEmployee(employee);

            if (updated) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/admin/dashboard?success=updated"
                );

                return;
            }

            request.setAttribute("employee", employee);
            request.setAttribute("error",
                "Employee update failed. Please check the details.");

        } catch (IllegalArgumentException e) {

            request.setAttribute("error",
                "Please enter a valid employee ID, salary and joining date.");

        }

        request.getRequestDispatcher(
            "/WEB-INF/views/edit-employee.jsp"
        ).forward(request, response);
    }
}

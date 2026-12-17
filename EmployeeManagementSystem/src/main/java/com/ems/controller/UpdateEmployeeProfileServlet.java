
package com.ems.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ems.model.User;
import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.impl.EmployeeServiceImpl;

@WebServlet("/employee/update-profile")
public class UpdateEmployeeProfileServlet extends HttpServlet {

    private EmployeeService employeeService;

    @Override
    public void init() {
        employeeService = new EmployeeServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInUser") == null) {

            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");

        Employee employee =
                employeeService.getEmployeeByUserId(user.getUserId());

        if (employee == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "Employee profile not found");
            return;
        }

        request.setAttribute("employee", employee);

        request.getRequestDispatcher(
                "/WEB-INF/views/update-profile.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInUser") == null) {

            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");

        Employee employee =
                employeeService.getEmployeeByUserId(user.getUserId());

        if (employee == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "Employee profile not found");
            return;
        }

        String employeeName = request.getParameter("employeeName");
        String contact = request.getParameter("contact");
        String address = request.getParameter("address");

        if (employeeName == null || employeeName.trim().isEmpty()
                || contact == null || contact.trim().isEmpty()) {

            request.setAttribute("error", "Name and contact are required.");
            request.setAttribute("employee", employee);

            request.getRequestDispatcher(
                    "/WEB-INF/views/update-profile.jsp")
                    .forward(request, response);
            return;
        }

        // Update only permitted fields
        employee.setEmployeeName(employeeName.trim());
        employee.setContact(contact.trim());
        employee.setAddress(address);

        boolean updated = employeeService.updateEmployee(employee);

        if (updated) {
            response.sendRedirect(
                    request.getContextPath() + "/employee/dashboard");
        } else {
            request.setAttribute("error", "Profile update failed.");
            request.setAttribute("employee", employee);

            request.getRequestDispatcher(
                    "/WEB-INF/views/update-profile.jsp")
                    .forward(request, response);
        }
    }
}
